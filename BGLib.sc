BGLib {

	classvar midiOuts;

	// a folder ending in "/" means every sound file in it
	*glob {|path|
		path = path.standardizePath;
		^if(path.endsWith("/"), { path ++ "*" }, { path })
	}

	*loadFolderSamples {|path="/Users/bjarni/Works/SND/impulses/*", server, action|
		var bufs;
		server = server ? Server.default;
		bufs = SoundFile.collect(this.glob(path)).collect { |sf| Buffer.read(server, sf.path) };
		if(action.notNil, { fork { server.sync; action.value(bufs) } });
		^bufs
	}

	// buffers keyed by file name without extension, e.g. d[\clicka]
	*loadFolderDict {|path, server, action|
		var dict = IdentityDictionary.new;
		server = server ? Server.default;
		SoundFile.collect(this.glob(path)).do { |sf|
			dict[PathName(sf.path).fileNameWithoutExtension.asSymbol] = Buffer.read(server, sf.path)
		};
		if(action.notNil, { fork { server.sync; action.value(dict) } });
		^dict
	}

	// one channel of a file as a Buffer; an Array of them for a folder, a glob or a list of paths
	*loadMono {|path, channel=0, server, action|
		var read, bufs;
		server = server ? Server.default;
		read = { |p| Buffer.readChannel(server, p.standardizePath, channels: [channel]) };
		bufs = case
			{ path.isString.not } { path.collect(read) }
			{ path.endsWith("/") or: { path.includes($*) } } {
				SoundFile.collect(this.glob(path)).collect { |sf| read.(sf.path) }
			}
			{ read.(path) };
		if(action.notNil, { fork { server.sync; action.value(bufs) } });
		^bufs
	}

	// the first `size` frames of each file as a wavetable buffer (2 * size frames)
	*loadWavetables {|path, size=4096, server, action|
		var bufs;
		server = server ? Server.default;
		bufs = SoundFile.collect(this.glob(path)).collect { |sf|
			var signal = Signal.newClear(size), file = SoundFile.openRead(sf.path);
			file.readData(signal); file.close;
			Buffer.loadCollection(server, signal.asWavetable)
		};
		if(action.notNil, { fork { server.sync; action.value(bufs) } });
		^bufs
	}

	// grain window: fast curved rise, short fall
	*grainWindow {|atk=0.1, rel=0.01, curves=#[8, -4], server|
		^Buffer.sendCollection(server ? Server.default, Env([0, 1, 0], [atk, rel], curves).discretize, 1)
	}

	// pattern values as raw samples, as many as fit in `dur` seconds
	*patternToBuffer {|pattern, dur=1, server, action|
		var n, stream = pattern.asStream, data = List.new, v;
		server = server ? Server.default;
		n = ((server.sampleRate ? 44100) * dur).asInteger;
		while { data.size < n and: { (v = stream.next).notNil } } { data.addAll(v.asArray) };
		^Buffer.loadCollection(server, data.keep(n), 1, action)
	}

	// crossfades a proxy to random values within ranges every lo to hi seconds; returns the Routine
	*wander {|target, ranges, lo=5, hi=15|
		^Routine {
			loop {
				var args = List.new;
				ranges.keysValuesDo { |key, range| args.add(key).add(rrand(range[0], range[1])) };
				target.xset(*args);
				rrand(lo, hi).wait;
			}
		}.play
	}

	// one MIDIOut per driver and port, created once
	*midiOut {|driver="IAC Driver", port="BG.Virtual"|
		var key = (driver ++ "/" ++ port).asSymbol;
		midiOuts = midiOuts ? IdentityDictionary.new;
		if(midiOuts[key].isNil, {
			if(MIDIClient.initialized.not, { MIDIClient.init; MIDIIn.connectAll });
			midiOuts[key] = MIDIOut.newByName(driver, port);
		});
		^midiOuts[key]
	}

	// map a CC onto anything that responds to set (Ndef, NodeProxy, Synth); returns the MIDIFunc
	*ccMap {|target, param, cc, lo=0, hi=1, warp=\lin, chan, post=false|
		var spec = ControlSpec(lo, hi, warp);
		if(MIDIClient.initialized.not, { MIDIClient.init; MIDIIn.connectAll });
		^MIDIFunc.cc({ |val|
			var v = spec.map(val / 127);
			target.set(param, v);
			if(post, { [param, v].postln });
		}, cc, chan)
	}

	// calls action.(amp) on every onset of source: a Function (graph), a Bus, or a hardware input index
	*onsetFollow {|source, thresh=0.5, action, odftype=\complex, server|
		var cmd = ("/onset" ++ UniqueID.next).asSymbol, synth, osc;
		server = server ? Server.default;
		synth = {
			var in = case
				{ source.isKindOf(Function) } { source.value }
				{ source.isKindOf(Bus) } { In.ar(source.index, source.numChannels) }
				{ SoundIn.ar(source) };
			in = in.asArray.sum;
			SendReply.kr(Onsets.kr(FFT(LocalBuf(512), in), thresh, odftype), cmd, Amplitude.kr(in));
			0
		}.play(server, addAction: \addToTail);
		osc = OSCFunc({ |msg| action.value(msg[3]) }, cmd, server.addr);
		synth.onFree { osc.free };
		^synth
	}

	// timestamped recording of the main outs; stop with s.stopRecording
	*rec {|name="rec", dir="~/Desktop/", numChannels=2, header="wav", sample="int24", duration, server|
		var path = dir.standardizePath +/+ name ++ "_" ++ Date.getDate.stamp ++ "." ++ header;
		server = server ? Server.default;
		server.recHeaderFormat = header;
		server.recSampleFormat = sample;
		server.record(path, 0, numChannels, duration: duration);
		^path
	}

	// one mono file per bus channel, for multichannel pieces and datasets
	*recordChannels {|name="rec", numChannels=2, duration=4, offset=0, dir="~/Desktop/record/", sample="int24", server, action|
		var paths, bufs, synths;
		server = server ? Server.default;
		dir = dir.standardizePath;
		File.mkdir(dir);
		paths = numChannels.collect { |i| dir +/+ name ++ "_" ++ (offset + i) ++ ".wav" };
		^Routine {
			SynthDef(\libDiskOut, { |bufnum, bus| DiskOut.ar(bufnum, In.ar(bus, 1)) }).add;
			bufs = numChannels.collect { Buffer.alloc(server, 262144, 1) };
			server.sync;
			bufs.do { |b, i| b.write(paths[i], "wav", sample, 0, 0, true) };
			server.sync;
			synths = bufs.collect { |b, i| Synth(\libDiskOut, [\bufnum, b, \bus, offset + i], server, \addToTail) };
			"Recording started".postln;
			duration.wait;
			synths.do(_.free);
			server.sync;
			bufs.do { |b| b.close; b.free };
			"Recording stopped".postln;
			action.value(paths);
		}.play
	}

	// runs a CDP program in Terminal, where CDP is on the PATH; returns the command
	*cdp {|program, input, output, params=""|
		var cmd = program + input.standardizePath.shellQuote + output.standardizePath.shellQuote + params;
		cmd.postln;
		cmd.runInTerminal;
		^cmd
	}

	*boot {|outs=16, ins=2, memSize=(8192 * 256), server, action|
		server = server ? Server.default;
		server.options.numOutputBusChannels = outs;
		server.options.numInputBusChannels = ins;
		server.options.memSize = memSize;
		server.waitForBoot(action);
		^server
	}

	// processes that take over a playing NF and fade it out

	*interrupt {|name, freq=10, output=0|
		var local = ("interrupt_" ++ name).asSymbol;
		var f1 = rrand(2.3, 7.5), f2 = rrand(3.2, 8.5);

		{
			NF(local, {
				var lpf=150, hpf=8000, gaina=1000, gainb=200, son = NF(name).ar;

				HPF.ar(SoftClipAmp8.ar(son, pregain:gaina)
				* EnvGen.ar(Env([0.2,0.1,0.0], [3,4,15])), Lag.ar(LFNoise0.ar(f1).range(hpf, hpf*2))) +
				BBandStop.ar(LPF.ar(SoftClipAmp8.ar(son, pregain:gainb)
				* EnvGen.ar(Env([0.2,0.1,0.0], [2,5,15])), Lag.ar(LFNoise0.ar(f2).range(lpf*0.25, lpf))),80, 0.1);

			}).play(output);

			0.1.wait;
			NF(name).stop;
			25.wait;
			NF(local).stop;

		}.fork;

	    NF(local)
	}

	*drop {|name, freq=1000, delay=0.2, decay=0.4,output=0|
		var local = ("drop_" ++ name).asSymbol, dur = rrand(12, 14);

		{
			NF(local, {
				var son = NF(name).ar;
				var modTo = EnvGen.ar(Env(Array.geom(4, rrand(6,10), rrand(2,4)), [dur/2,dur/4,dur/6]));
				var filter = EnvGen.ar(Env(Array.series(4, rrand(freq,freq*5), rrand(freq *1.5,freq*4.5)), [dur/2,dur/4,dur/6]));
				var hpfSound = HPF.ar(son.tanh.distort, LFPar.ar( LFNoise1.ar(rrand(1,10)).range(modTo/4,modTo)).range(filter/4,filter));
				CombC.ar(hpfSound, 0.8, delay, decay) * EnvGen.ar(Env([1,0.75,0.5,0.0], [dur/6,dur/4,dur/2]));
			}).play(output);

			0.5.wait;
		    NF(name).stop;
			dur.wait;
			NF(local).stop;

	 	}.fork;

		^NF(local)
	}

	*disturb {|name, freq=1000, mod=28, delay=0.2, feedback = 0.9,output=0|
		var local = ("disturb_" ++ name).asSymbol;
		var dur = rrand(20, 25);

		{
			NF(local, {
				var son = NF(name).ar;
				var bpf = LFNoise1.kr(XLine.kr(3,40,dur)).range(freq,(freq*8).min(15000));
				var q = XLine.kr(4,1,dur);
				var sig = Fb({|fbSig| BPF.ar(fbSig * feedback + son, bpf, q).tanh; }, 1.0, delay.min(1.0));
				// Feedback Quark is required, Quarks.install("Feedback")
				sig = LPF.ar(son, 80) + sig;
				sig = sig * EnvGen.ar(Env([1,0.8,0.5,0.0], [dur/2,dur/3,dur/4]));
				sig = XFade2.ar(sig, sig * LFNoise0.ar(mod).range(0.2,1.2), XLine.kr(-1, 1, dur/3));
				sig * EnvGen.ar(Env([1,0.75,0.5,0.0], [dur/2,dur/2,dur/2])) * 0.4;
			}).play(output);

			0.1.wait;
			NF(name).stop;
			(dur).wait;
			NF(local).stop;

		}.fork;

		^NF(local)
	}

	*hinder {|name,freq=2000,output=0|
		var local = ("hinder_" ++ name).asSymbol;
		var dur = rrand(11, 13);

		{
			NF(local, {
				var son = NF(name).ar;
				var inFreq = Mix.ar(Tartini.kr(son));
				var signal = LeastChange.ar(son, BBandStop.ar(Gendy1.ar(minfreq:inFreq/2,maxfreq:inFreq/3), freq, 0.01));
				HPF.ar(signal * 0.1, XLine.ar(40, 2000, dur)) * EnvGen.ar(Env([1,0.75,0.5,0.0], [dur/2,dur/2,dur/4]));
			}).play(output);

			0.1.wait;
			NF(local).play;
			NF(name).stop;
			(dur).wait;
			NF(local).stop;

		}.fork;

		^NF(local)
	}

	*cut {|name, inFreq=100,output=0|
		var local = ("cut_" ++ name).asSymbol;
		var dur = rrand(9, 14);

		{
			NF(local, {
				var son = \in.ar([0,0]);
				var side = Limiter.ar((son.squared + (50*son))/(son.squared + ((50-1)*son) + 1), 0.7);
				var side2 = MoogFF.ar(side, LFNoise2.ar(inFreq/Line.kr(1, 40, dur)).range(inFreq,inFreq*4));
				var signal = Compander.ar(son, side2, 0.1, 1, 0.1, 0.01, 0.1);
				var hpfSound = HPF.ar(signal.fold2(SinOsc.ar(inFreq/rrand(20,40))) + side2, XLine.ar(40, 8000, dur));
				hpfSound * EnvGen.ar(Env([1,0.75,0.5,0.0], [dur/2,dur/2,dur/4]));
			}).play(output);

			0.1.wait;
			NF(name).stop;
			NF(local).stop;
		}.fork;

		^NF(local)
	}

	*fspread {|nodes, range=10000, base=100, mult=10, bw=0.5, delFrom=1, delTo=2, output=0, emit, cb|

		var amount = range / nodes.size;

		{
			nodes.do {|node,i|
				NF(OF.key(node, "fspread"), {
					var snd = BBandPass.ar(node.ar, base + ( amount * i ), bw);
					snd * (mult / nodes.size)
				}).play(output);

				if(emit.notNil, { emit.(node.key) });
				rrand(delFrom,delTo).wait
			};

			if(cb.notNil, { cb.() })

		}.fork
	}
}
