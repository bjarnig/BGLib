EPCA {

	classvar <>index;

	*attach {|process|

		("EPCA" ++ EPCA.index).postln;

		if(EPCA.index.isNil, { EPCA.index = 0; });

		EPCA.index = EPCA.index + 1;

		if(EPCA.index == 1, {
			EPC.sund(10,20,0.01,0.002,2);
		});

		if(index == 2, {
			EPC.silk(9,15,0.2,0.8);
		});

		if(index == 3, {
			EPC.xchrds();
		});
	}

	*bind {|env, ind|

		if(ind.notNil, { index = ind });

		("EPCA" ++ EPCA.index).postln;

		if(EPCA.index.isNil, { EPCA.index = 0; });

		EPCA.index = EPCA.index + 1;

		if(index == 3, {
			env[\epcevents].chordsa();
		});

		if(index == 4, {
			EPC.sirr();
		});
	}

	*follow {|env, dur=20, freq=2000, amp=1.0|

		Routine {

			Ndef(\pulsesound, {|trig=4|
	var freqx = freq + 20;

	RLPF.ar(Blip.ar(
		[
		LFNoise2.ar(0.1).range(freqx, freqx*1.2),
		LFNoise2.ar(0.2).range(freqx*0.98, freqx*1.25),
		LFNoise2.ar(0.15).range(freqx*0.95, freqx*1.12),
		LFNoise2.ar(0.05).range(freqx*0.97, freqx*1.3),
		]
	), 800) * EnvGen.ar(Env.perc(0.03, 0.05), Impulse.ar(7))
	* EnvGen.ar(Env([0,1,1,0], [1,10,10])) * 1.3;
}).play(out:0);

			(dur * 0.5).wait;

			Ndef(\pulsesound2, {|trig=4|
	var freqx = freq * 0.5;
	RLPF.ar(Blip.ar(
		[
		LFNoise2.ar(0.1).range(freqx, freqx*1.2),
		LFNoise2.ar(0.2).range(freqx*0.98, freqx*1.25),
		LFNoise2.ar(0.15).range(freqx*0.95, freqx*1.12),
		LFNoise2.ar(0.05).range(freqx*0.97, freqx*1.3),
		]
	), 800) * EnvGen.ar(Env.perc(0.03, 0.05), Impulse.ar(9))
	* EnvGen.ar(Env([0,1,1,0], [1,10,10])) * 1.3;
}).play(out:4);

			(dur * 0.5).wait;

			Ndef(\pulsesound).clear(8);

			Ndef(\pulsesound2).clear(8);

		}.play
	}

	*observe {|env, dur=20,freq=1000,amp=1.0|

		Routine {

			NF(\dustpa, {
		var freqx = freq + 5;
		RLPF.ar(Saw.ar( LFNoise2.ar([0.1, 0.15, 0.05, 0.2], 0.5).range(freqx, freqx*Array.rand(4, 0.9,1.5))), 800)
		* EnvGen.ar(Env.perc(0.004, 0.02), Impulse.ar(10)) * 0.6;
	}).play(out:0);

			(dur * 0.5).wait;

			NF(\dustpb, {
		var freqx = freq - 5;
		RLPF.ar(Saw.ar( LFNoise2.ar([0.1, 0.15, 0.05, 0.2], 0.5).range(freqx, freqx*Array.rand(4, 0.5,2.0))), 800)
		* EnvGen.ar(Env.perc(0.004, 0.02), Impulse.ar(5)) * 0.6;
	}).play(out:4);

			(dur * 0.5).wait;


			Ndef(\dustpa).clear(8);

			Ndef(\dustpb).clear(8);

		}.play
	}

	*thickness {|env, rate=1|
		env[\epcevents].thickness(rate);
	}

	*hole {|env, freq=1|

	{

		NF(\ringa, {
	Greyhole.ar(
		PlayBuf.ar(1, ~icl.dolico).mod(LFNoise1.ar([freq,freq*1.3])),
		2, 0.5, 0.5, 0.5, 1.01) * EnvGen.ar(Env([1,1,0],[1,15]))
	* 0.05 }).play(out:[2,3]);

	NF(\ringb, {
	Greyhole.ar(
		PlayBuf.ar(1, ~icl.dolico).mod(LFNoise1.ar([freq*0.5,freq*1.8])),
		2, 0.5, 0.5, 0.5, 1.01) * EnvGen.ar(Env([1,1,0],[1,15]))
	* 0.05 }).play(out:[4,5]);

	25.wait;

	NF(\ringa).clear(3);
	NF(\ringb).clear(3);

	}.fork

	}

	*proc {

		var a;

		NF(\pa).stop(3);

		a = NF(\pc, {
			|ev, dffreq=0.5, dffiltf=50, dffiltt=10000|
			var chain = FFT(LocalBuf(2048), NF(\pa).ar );
			var centroid = SpecCentroid.kr(chain) * LFNoise1.kr(dffreq).exprange(0.001,0.2);
			var in = NF(\pa).ar.thresh(SinOsc.ar(centroid * 0.08));
			var pr = DFM1.ar(NF(\pa).ar,LFDNoise1.ar(centroid * 0.05).range(dffiltf,dffiltt),
				SinOsc.kr(centroid * 0.05).range(0.82,0.95),1,0,0.005,0.7);
			XFade2.ar(NF(\pa).ar, pr, 0.0, 0.5)
		}).play;

		^a

	}

	*destiny {|name|

var desta = {|name="desta", output=0, freq=2000, delay=0.1, decay=0.8|
	var local = ("drop_" ++ name).asSymbol, dur = rrand(16, 23);

	Tdef((\td ++ local).asSymbol, {
		NF(local, {
			var son = NF(name).ar;
			var modTo = EnvGen.ar(Env(Array.geom(4, rrand(6,10), rrand(2,4)), [dur/2,dur/4,dur/6]));
			var filter = EnvGen.ar(Env(Array.series(4, rrand(freq,freq*5), rrand(freq *1.5,freq*4.5)), [dur/2,dur/4,dur/6]));
			var hpfSound = HPF.ar(son.tanh.distort, LFPar.ar( LFNoise1.ar(rrand(1,10)).range(modTo/4,modTo)).range(filter/4,filter));
			CombC.ar(son, 0.8, delay, decay) * EnvGen.ar(Env([0.0,1.0,0.5,0.0], [dur/6,dur/4,dur/2]));
		}).play(output);
		0.5.wait;
		NF(name).stop(3);
		dur.wait;
		NF(local).clear(2);
		NF(name).clear(2);
		}).fork;
};

var destb = {|name, output=0, freq=800, mod=28, delay=0.1, feedback = 0.99|
	var local = ("disturb_" ++ name).asSymbol;
	var dur = rrand(16, 23);

	Tdef((\td ++ local).asSymbol, {
		NF(local, {
			var son = NF(name).ar;
			var bpf = LFNoise1.kr(XLine.kr(3,40,dur)).range(freq,(freq*8).min(15000));
			var q = XLine.kr(4,1,dur);
			var sig = Fb({|fbSig| BPF.ar(fbSig * feedback + son, bpf, q).tanh; }, 1.0, delay.min(1.0));
			// Feedback Quark is required, Quarks.install("Feedback")
			sig = LPF.ar(son, 80) + sig;
			sig = sig * EnvGen.ar(Env([1,0.8,0.5,0.0], [dur/2,dur/3,dur/4]));
			sig = XFade2.ar(sig, sig * LFNoise0.ar(mod).range(0.2,1.2), XLine.kr(-1, 1, dur/3));
			sig * EnvGen.ar(Env([0,0.95,0.5,0.0], [dur/4,dur/2,dur/2])) * 0.4;
		}).play(output);

		0.5.wait;
		NF(name).stop(3);
		dur.wait;
		NF(local).clear(2);
		NF(name).clear(2);

		}).fork;
};

var destc = {|name, output=0,freq=2000|
	var local = ("hinder_" ++ name).asSymbol;
	var dur = rrand(16, 23);

	{
		NF(local, {
			var son = NF(name).ar;
			var inFreq = Mix.ar(Tartini.kr(son));
			var signal = Limiter.ar(LeastChange.ar(son, BBandStop.ar(Gendy1.ar(minfreq:inFreq/2,maxfreq:inFreq/3), freq, 0.01)), 0.8);
			Sanitize.ar(HPF.ar(signal * 0.1, XLine.ar(40, 2000, dur)) * EnvGen.ar(Env([0.5,0.75,0.5,0.0], [dur/2,dur/2,dur/4])));
		}).play(output);

		0.5.wait;
		NF(name).stop(3);
		dur.wait;
		NF(local).clear(2);
		NF(name).clear(2);

	}.fork;
};

var destd = {|name, output=0, inFreq=500|
	var local = ("cut_" ++ name).asSymbol;
	var dur = rrand(16, 23);

	{
		NF(local, {
			var son = \in.ar([0,0]);
			var side = Limiter.ar((son + (50*son))/(son + ((50-1)*son) + 1), 0.6) * 0.2;
			var side2 = MoogFF.ar(side, LFNoise2.ar(inFreq/Line.kr(1, 40, dur)).range(inFreq,inFreq*4));
			var signal = Compander.ar(son, side2, 0.1, 1, 0.1, 0.01, 0.1);
			var hpfSound = HPF.ar(signal.fold2(SinOsc.ar(inFreq/rrand(20,40))) + side2, XLine.ar(120, 8000, dur));
			hpfSound * EnvGen.ar(Env([0.5,0.8,0.5,0.0], [dur/4,dur/2,dur/2]));
		}).play(output);

		0.5.wait;
		NF(name).stop(3);
		dur.wait;
		NF(local).clear(2);
		NF(name).clear(2);
	}.fork;
};

var deste = {|name, output=0, inFreq=500|
	var local = ("cut_" ++ name).asSymbol;
	var dur = rrand(16, 23);

	{
		NF(local, {
			var son = \in.ar([0,0]);
			var side = Limiter.ar((son + (50*son))/(son + ((50-1)*son) + 1), 0.6) * 0.2;
			var side2 = MoogFF.ar(side, LFNoise2.ar(inFreq/Line.kr(1, 40, dur)).range(inFreq,inFreq*4));
			var signal = Compander.ar(son, side2, 0.1, 1, 0.1, 0.01, 0.1);
			var hpfSound = HPF.ar(signal.fold2(SinOsc.ar(inFreq/rrand(20,40))) + side2, XLine.ar(120, 8000, dur));
			hpfSound * EnvGen.ar(Env([0.5,0.8,0.5,0.0], [dur/4,dur/2,dur/2])) * 0.25;
		}).play(output);

		0.5.wait;
		NF(name).stop(3);
		dur.wait;
		NF(local).clear(2);
		NF(name).clear(2);
	}.fork;
};

	if(name == \pa, { destb.(name) });
	if(name == \pb, { desta.(name, [1,3,5,7]) });
	if(name == \pc, { destb.(name) });
	if(name == \pd, { desta.(name) });
	if(name == \ta, { destc.(name) });
	if(name == \tb, { deste.(name) });
	if(name == \in, { destb.(name) });
	if(name == \co, { desta.(name) });
	if(name == \sw, { destb.(name) });
	if(name == \bi, { destd.(name) });
	if(name == \bc, { destb.(name) });
	if(name == \iv, { desta.(name) });
	if(name == \gl, { destb.(name) });
	if(name == \sp, { desta.(name) });
	if(name == \dw, { destb.(name) });
	if(name == \lr, { desta.(name) });
	if(name == \pr, { destb.(name) });

}

}

