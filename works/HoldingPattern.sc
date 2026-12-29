HP {

	classvar <>mo, <>winenvbuf, <>winenvbufx;

	*loadBuffers {|interpreter, path="/Users/bjarni/Works/Adapt/Holding-Pattern/code/bootstrap/HP.Buffers.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSynths {|interpreter, path="/Users/bjarni/Works/Adapt/Holding-Pattern/code/bootstrap/HP.Synths.scd"|
		interpreter.compileFile(path).value;
	}

	// should these go to the lang libs?
	*loadGrainBuffers {

		var winenv = Env([0, 1, 0], [0.1, 0.01], [8, -4]);
		var winenvx = Env([0, 1, 0], [0.1, 0.02], [8, -4]);

		HP.winenvbufx = Buffer.sendCollection(Server.default, winenvx.discretize, 1);
	    HP.winenvbuf = Buffer.sendCollection(Server.default, winenv.discretize, 1);
	}

	*load {|interpreter, driver="IAC Driver", port="BG.Virtual"|

		{
			' '.postln;
			'- HP load starts -'.postln;
			' '.postln;

			Server.default.waitForBoot({

				HP.loadSynths(interpreter);
				HP.loadBuffers(interpreter);
				HP.loadGrainBuffers(interpreter);

				MIDIClient.init; MIDIIn.connectAll;
				HP.mo = MIDIOut.newByName(driver, port);

				CmdPeriod.add {
					HP.mo.noteOn(0, 1)
				};

				' '.postln;
				'- HP load completes -'.postln;
				' '.postln;
			});

		}.fork;
	}

	*envmc {|name=\lc, levels=#[120,122,120], times=#[0.5,0.5], ccnum=7, ccchan=0, count=100, wait=0.1|
		Tdef(name, {
			var env = Env(levels, times);
			inf.do {
				count.do {|i|
					HP.mo.control(ccchan, ccnum, env[i/count]);
					wait.wait;
				}
			}
		}).play;
	}

	*image {|index, chan=0|
		Pbind(\midinote, index, \dur, Pseq([1]), \midiout, HP.mo, \type, \midi, \chan, chan).play;
	}

	*spray {|dur=4, output=6, bufs|

		Routine {

			var process = {
				var index = LFNoise0.ar(LFNoise1.ar(0.6).range(1.0,4.0))
				.range(bufs[0].bufnum, bufs[bufs.size - 1].bufnum);

				Out.ar(output, (PlayBuf.ar(2,index,1.8!2,1,0,1) * 0.6 +
					PlayBuf.ar(2,index,1.2!2,1,0,1) * 0.6));
			}.play;

			dur.wait;
			process.free;

		}.play;
	}

	*clock {
		var lc = LinkClock(105/60).latency_(Server.default.latency);
		FlowMap(\avhb, PulseSet(\amp, 0.0)).play(lc);
		FlowMap(\avhc, PulseSet(\chan, 10, \midiout, HP.mo, \type, \midi)).play(lc);
		FlowMap(\avhd, PulseSet(\amp, 0.0)).play(lc);
		NF(\grva).proxyspace.clock = lc;
		NF(\grvab).proxyspace.clock = lc;
		NF(\grva).fadeTime = 10;
		NF(\grvb).fadeTime = 5;
		"## clocks started".postln;
		^lc;
	}

	*bouncing {|hpl|

		Tdef("illusive-state-a", {

	var hifreqa = 100, rateMulta=1.0, rateMultb=1.0;
	var hifreqb = 200, rateMultc=1.0, rateMultd=1.0;

	NF(\txtn, {
		var buf = hpl.ghm4.bufnum, trig, index, first, last, envbuf=HP.winenvbuf.bufnum, ampEnv;
		trig = Impulse.ar( EnvGen.ar( Env([5,30,10,5,20,1]*rateMultb,[5,10,10,5], [2-8]) ) );
		ampEnv = EnvGen.ar( Env([0.0,0.9,0.3,1.0,0.0],[5,10,5,10], [2-8,2-8]));
		RLPF.ar(GrainBuf.ar(2, trig, 0.3, buf, 0.18, -0.8, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.2,0.7), inf)), envbuf, 512, 40 * ampEnv),
			hifreqa * 8, 0.05)
	}).play(out:10);

	25.wait;

	"come on".postln;

	NF(\txtnb, {
		var buf = hpl.ghm4.bufnum, trig, index, first, last, envbuf=HP.winenvbufx.bufnum, ampEnv;
		trig = Impulse.ar( EnvGen.ar( Env([8,4,10,5,20,1]*rateMultb,[5,10,10,5], [2-8]) ) );
		ampEnv = EnvGen.ar( Env([1,0.9,0.3,1.0,0.0],[5,10,5,10], [2-8,2-8]));
		GrainBuf.ar(2, trig, 0.3, buf, 0.12, 0.8, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.2,0.7), inf)), envbuf, 32, 30 * ampEnv)
	}).play(out:10);

	25.wait;

	NF(\txtn).clear(5);
	NF(\txtnb).clear(5);

}).play;

	}

	*ball {|hpl|
		Tdef("illusive-state-ba", {

	var hifreqa = 100, rateMulta=1.0, rateMultb=1.0;
	var hifreqb = 100, rateMultc=1.0, rateMultd=1.0;

	FlowMap(\illusive, PulseSet(\midinote, 20, \dur, Pseq([1]), \midiout, HP.mo, \type, \midi)).play;
	NF(\pointy).fadeTime = 10;

	NF(\txtn3, {
		var buf = hpl.gibxyx.bufnum, trig, ampEnv, index, first, last, envbuf=HP.winenvbuf3.bufnum;
		trig = Impulse.ar( EnvGen.ar( Env([7,13,14,10]*rateMultb,[5,10,15], [2-8]) ) );
		ampEnv = EnvGen.ar( Env([1,0.9,0.7,1.0,0.0],[5,10,5,10], [2-8,2-8]));
		HPF.ar(
			GrainBuf.ar(6, trig, 0.3, buf, 0.8, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.0,1.0), inf)), envbuf, 512, 3 * ampEnv),
			Line.ar(18000,20, 10));
	}).play(out:10);

	20.wait;

	"## yeah".postln;

	NF(\txtn3b, {
		var buf = hpl.gibxyx.bufnum, trig, ampEnv, index, first, last, envbuf=HP.winenvbuf3.bufnum;
		trig = Impulse.ar( EnvGen.ar( Env([7,13,14,0.1]*rateMultc,[5,10,25], [2-8]) ) );
		ampEnv = EnvGen.ar( Env([1,0.9,0.7,1.0,0.0],[5,10,5,10], [2-8,2-8]));
		RLPF.ar(
			GrainBuf.ar(6, trig, 0.3, buf, 0.8, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.0,1.0), inf)), envbuf, 512, 80 * ampEnv),
			Line.ar(10, 120, 10), 0.1);
	}).play(out:10);

	20.wait;

	NF(\txtn3).clear(5);
	NF(\txtn3b).clear(5);

}).play;

	}

}

FlowMap : Pdef {}

PulseSet : Pbind {}

