EPC {

	classvar <>events;

	*loadBuffers {|interpreter, path="/Users/bjarni/Works/Adapt/Ever-Present-Change/code/lib/buffers.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSynths {|interpreter, path="/Users/bjarni/Works/Adapt/Ever-Present-Change/code/lib/synths.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSpatial {|interpreter, path="/Users/bjarni/Works/Adapt/Ever-Present-Change/code/lib/spatial.scd"|
		interpreter.compileFile(path).value;
	}

	*loadEvents {|interpreter, path="/Users/bjarni/Works/Adapt/Ever-Present-Change/code/lib/events.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSingular {|interpreter, path="/Users/bjarni/Works/Adapt/Ever-Present-Change/code/lib/singular.scd"|
		interpreter.compileFile(path).value;
	}

	*stopSingular {
		Pdef(\struct).stop;
	}

	*load {|interpreter, environment|

		"- EPC. load starts -".postln;
		"".postln;

		interpreter.postln;
		Ndef.clear; NF.clear;
		EPCA.index = 0;

		Server.default.waitForBoot {

			HP.load(interpreter);
			1.wait;
			Server.default.sync; 0.2.wait;

			EPC.loadSynths(interpreter);
			EPC.loadBuffers(interpreter);
			EPC.loadSpatial(interpreter);
			EPC.loadEvents(interpreter);
			//EPC.loadSingular(interpreter);

			if(environment[\of].notNil,{ ~of = nil });
			environment[\of] = OF(interpreter);

			Server.default.sync; 0.2.wait;
			//EPCPost.activate();

			"".postln;
			"- EPC. load complete -".postln;
		}
	}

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

	*silk {|durFrom = 23, durTo = 34, offsetMult = 0.3, freqMult = 0.8, amp = 1.0|

	var offsets = Array.series(8, 0.1, 0.002) * offsetMult;
	var dur = 0.2;

	Pmono(\komal2,
		\out, (0..7),
		\amp, Ptuple( {
			Pseg( Pseq([0.0, 0.3, 0.0001, 0.4, 0.001, 0.0], inf),
			Pseq( Array.rand(6,durFrom,durTo)), \linear) } ! 4) * amp,
		\freq, ([1,2,3,4] * Pdup(8, Pseq([0.5,0.25,0.75,1] * freqMult,inf))),
	 	\offset, offsets,
		\rel, 0.1,
		\dur, dur
	).play;

	}

	*sund {|durFrom = 23, durTo = 34, offsetMult = 0.2, freqMult = 0.05, amp = 0.5|

	var offsets = Array.series(8, 0.01, 0.002) * offsetMult;
	var dur = 0.5;

	Pmono(\komal4,
		\out, (0..7),
		\amp, Ptuple( { Pseg( Pseq([0.0, 0.3, 0.0001, 0.4, 0.001, 0.0], inf),
			  Pseq( Array.rand(6,durFrom,durTo)), \linear) } ! 4) * amp,
		\freq, ([1,2,3,4] * Pdup(8, Pseq([0.5,0.25,0.75,1] * freqMult,inf))),
	 	\offset, offsets,
		\rel, 0.1,
		\dur, dur
	).play

	}

	*sirr {|durFrom = 23, durTo = 34, offsetMult = 0.2, freqMult = 0.05, amp = 1.0|

	var offsets = Array.series(8, 0.01, 0.002) * offsetMult;
	var dur = 0.5;

	Pmono(\komal6,
		\out, (0..7),
		\amp, Ptuple( { Pseg( Pseq([0.0, 0.3, 0.001, 0.4, 0.01, 0.0], inf),
			  Pseq( Array.rand(6,durFrom,durTo)), \linear) } ! 4) * amp,
		\freq, ([1,2,3,4] * Pdup(8, Pseq([0.5,0.25,0.75,1] * freqMult,inf))),
	 	\offset, offsets,
		\rel, 0.01,
		\dur, dur
	).play

	}

	*setup {|env|
		env[\epcevents].load();
	}

	*xchrds {
		EPC.events.chordsa();
	}

}
