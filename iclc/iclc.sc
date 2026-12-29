ICLC {

	*loadBuffers {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/buffers.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSynths {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/synths.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSpatial {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/spatial.scd"|
		interpreter.compileFile(path).value;
	}

	*residue {|index, mo|

		switch(index,

			1, { Pdef(\struct, Pbind(\midinote, 0, \dur, 2, \midiout, mo, \type, \midi)).play; },
			2, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(0,1,23)), \dur, Pwhite(10.0,12.0), \midiout, mo, \type, \midi)).play; },
			3, { Pdef(\struct, Pbind(\midinote, Pwhite(0,12), \dur, Pwhite(2.0,4.0), \midiout, mo, \type, \midi)).play; },
			4, { Pdef(\struct, Pbind(\midinote, Pwhite(12,24), \dur, Pwhite(0.2,0.3), \midiout, mo, \type, \midi)).play; },
			5, { Pdef(\struct, Pbind(\midinote, Prand([12,11],inf), \dur, Pbrown(0.1,2.9,0.1), \midiout, mo, \type, \midi)).play; },
			6, { Pdef(\struct, Pbind(\midinote, Prand([9,5],inf), \dur, Pseq([2.2,5.4],inf), \midiout, mo, \type, \midi)).play; },
			7, { Pdef(\struct, Pbind(\midinote, Pbrown(0,24,2), \dur, Pwhite(0.12,0.29), \midiout, mo, \type, \midi)).play; },
			8, { Pdef(\struct, Pbind(\midinote, 24, \dur, 2, \midiout, mo, \type, \midi)).play; },
			9, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(24,1,20)), \dur, Pwhite(8,11), \midiout, mo, \type, \midi)).play; },
			10, { Pdef(\struct, Pbind(\midinote, Pwhite(24,32), \dur, Pwhite(0.8,1.6), \midiout, mo, \type, \midi)).play; },
			11, { Pdef(\struct, Pbind(\midinote, Pwhite(23,43), \dur, Pwhite(0.2,0.4), \midiout, mo, \type, \midi)).play; },
			12, { Pdef(\struct, Pbind(\midinote, Prand([33,31,37],inf), \dur, Pbrown(0.1,1.9,0.1), \midiout, mo, \type, \midi)).play; },
			13, { Pdef(\struct,Pbind(\midinote, Pseq([31,31,31,35],inf), \dur, 1.6, \midiout, mo, \type, \midi)).play; },
			14, { Pdef(\struct, Pbind(\midinote, Prand([43],inf), \dur, 8, \midiout, mo, \type, \midi)).play; },

			15, { Pdef(\struct, Pbind(\midinote, 44, \dur, 16, \midiout, mo, \type, \midi)).play },
			16, { Pdef(\struct, Pbind(\midinote, 44, \dur, Pwhite(1.2,2.2), \midiout, mo, \type, \midi)).play },
			17, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(44,1,10)), \dur, Pwhite(8,12), \midiout, mo, \type, \midi)).play; },

			18, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(54,1,10)), \dur, Pn(Pseries(0.1,0.1,100)), \midiout, mo, \type, \midi)).play; },
			19, { Pdef(\struct, Pbind(\midinote, Prand([55,57],inf), \dur, Pbrown(0.004,0.6,0.1), \midiout, mo, \type, \midi)).play; },
			20, { Pdef(\struct, Pbind(\midinote, Prand([59,60],inf), \dur, Prand([0.8,0.1,1.2],inf), \midiout, mo, \type, \midi)).play; },
			21, { Pdef(\struct, Pbind(\midinote, 65, \dur, 6.8, \midiout, mo, \type, \midi)).play; },
			22, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(65,1,12)), \dur, Pwhite(4,8), \midiout, mo, \type, \midi)).play; },
			23, { Pdef(\struct, Pbind(\midinote, Pwhite(71,78), \dur, Pwhite(0.5,1.2), \midiout, mo, \type, \midi)).play; },
			24, { Pdef(\struct, Pbind(\midinote, Pwhite(73,75), \dur, Pseq([Pwhite(2.5,4.2,8), Pwhite(0.5,1.2,12)], inf), \midiout, mo, \type, \midi)).play; },
			25, { Pdef(\struct, Pbind(\midinote, 74, \dur, Pwhite(2.3,3.9), \midiout, mo, \type, \midi)).play; },
			26, { Pdef(\struct, Pbind(\midinote, 74, \dur, Pseq([1,1.2,1,6,0.8,0.2,2.0],inf), \midiout, mo, \type, \midi)).play; },

			27, { Pdef(\struct, Pbind(\midinote, Pseq([77]), \midiout, mo, \type, \midi)).play; },
			28, { Pdef(\struct, Pbind(\midinote, Pseq([78]), \midiout, mo, \type, \midi)).play },
			29, { Pdef(\struct, Pbind(\midinote, Pseq([79]), \midiout, mo, \type, \midi)).play },
			30, { Pdef(\struct, Pbind(\midinote, Pseq([80]), \midiout, mo, \type, \midi)).play },
			31, { Pdef(\struct, Pbind(\midinote, Pseq([81]), \midiout, mo, \type, \midi)).play },
			32, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(82,1,19)), \dur, 4, \midiout, mo, \type, \midi)).play },

			33, { Pdef(\struct, Pbind(\midinote, 100, \dur, 4, \midiout, mo, \type, \midi)).play },
			34, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(100,1,10)), \dur, 20, \midiout, mo, \type, \midi)).play; },
			35, { Pdef(\struct, Pbind(\midinote, 106, \dur, 1, \midiout, mo, \type, \midi)).play },
			36, { Pdef(\struct, Pbind(\midinote, 108, \dur, 1, \midiout, mo, \type, \midi)).play },
			37, { Pdef(\struct, Pbind(\midinote, Pseq([106,108],inf), \dur, Pn(Pseries(0.05,0.05, 20)), \midiout, mo, \type, \midi)).play },
			38, { Pdef(\struct, Pbind(\midinote, 109, \dur, 1, \midiout, mo, \type, \midi)).play },
			39, { Pdef(\struct, Pbind(\midinote, 110,  \dur, Pseq([10]), \midiout, mo, \type, \midi)).play },
			40, { Pdef(\struct, Pbind(\midinote, 111,  \dur, Pseq([10]), \midiout, mo, \type, \midi)).play },
			41, { Pdef(\struct, Pbind(\midinote, 112,  \dur, Pseq([10]), \midiout, mo, \type, \midi)).play },
			42, { Pdef(\struct, Pbind(\midinote, 113, \dur, 12, \midiout, mo, \type, \midi)).play },
			43, { Pdef(\struct, Pbind(\midinote, Pseries(113,1,6), \dur, Pwhite(10,15), \midiout, mo, \type, \midi)).play },
			44, { Pdef(\struct, Pbind(\midinote, 115, \dur, Pseq([Pwhite(0.5,1.2,12),Pwhite(1.5,2.2,2),Pwhite(0.2,0.3,8)],inf), \midiout, mo, \type, \midi)).play },
			45, { Pdef(\struct, Pbind(\midinote, 119, \dur, 3, \midiout, mo, \type, \midi)).play },
			46, { Pdef(\struct, Pbind(\midinote, Pn(Pseries(119,1,3)), \dur, 8, \midiout, mo, \type, \midi)).play },

			47, { Pdef(\struct, Pbind(\midinote, 120, \dur, Pseq([Pbrown(0.4,1.8,0.2,12),Pbrown(1.8,2.6,0.3,8)],inf), \midiout, mo, \type, \midi)).play },
			48, { Pdef(\struct, Pbind(\midinote, 119, \dur, Pseq([Pbrown(0.1,0.3,0.1,4),Pbrown(1.8,4.6,0.3,8)],inf), \midiout, mo, \type, \midi)).play },
			49, { Pdef(\struct, Pbind(\midinote, Pseq([122],1), \dur, 1, \midiout, mo, \type, \midi)).play; },
			50, { Pdef(\struct, Pbind(\midinote, 122, \dur, 1004, \midiout, mo, \type, \midi)).play }
		)
	}

	*load {|interpreter, environment|

		interpreter.postln;
		NF.clear;

		Server.default.waitForBoot {

			ICLC.loadSynths(interpreter);
			ICLC.loadBuffers(interpreter);
			ICLC.loadSpatial(interpreter);

			if(environment[\of].notNil,{ ~of = nil });
			if(environment[\sim].notNil,{ ~sim = nil });

			environment[\of] = OF(interpreter);
			environment[\sim] = BrutesAndBullies(interpreter);

			Server.default.sync; 0.2.wait;
			environment[\sim].init();

			MIDIClient.init;
			Server.default.sync; 0.2.wait;

			environment[\mo] = MIDIOut.newByName("IAC Driver", "BG.Virtual");
			environment[\trace] = Trace(interpreter);
			environment[\interrupt] = Intervention();
			environment[\trace].synthesis();

			NF(\pointb).fadeTime = 3;

			"## loading complete".postln;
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
}
