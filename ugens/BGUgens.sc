BGFilterDistortion : UGen {

	*ar { arg in = 0.0, freq = 440.0, rq = 1.0, mul = 1.0, add = 0.0;
		^RLPF.ar(in, freq, rq).madd(mul, add).distort
	}
}

BGDistAttack : UGen {

	*ar { arg in=0.0, dur=2, delay=0, type=1, focus=0.9, shape=1, freq=20.0, mul=1.0, add=0.0;
		var out, dist;

		dist = [
            in.mod(LFNoise1.ar(freq)),
		    in.thresh(SinOsc.ar(freq)),
		    in.scaleneg(LFSaw.ar(freq)),
            in.fold2(LFNoise1.ar(freq))
        ];

	    dist = SelectXFocus.ar(type, dist, focus, true);
		out = in * EnvGen.ar(Env([1,1,0], [delay, dur], [shape]));
		out = out + (dist * EnvGen.ar(Env([0,0,1], [delay, dur], [shape])));
		^out.madd(mul, add)
	}
}

BGLFOMovement : UGen {

	*kr { arg freqFrom=0.1, freqTo=5, duration=5, type=0, focus=0.9, mul=1.0, add=0.0;
		var out, mod = XLine.kr(freqFrom, freqTo, duration);
		var shapes = [
			SinOsc.kr(mod);
			Saw.kr(mod);
			LFTri.kr(mod);
			LFNoise2.kr(mod);
		];

		out = SelectXFocus.ar(type, shapes, focus, true);
		^out.madd(mul, add)
	}
}

BGLFNoiseEnv : UGen {

	*ar { arg freqFrom=100, freqTo=2, atk=1, sus=3, rel=4, type=0, focus=1, mul=1.0, add=0.0;
		var line = XLine.kr(freqFrom, freqTo, atk + sus + rel);
		var noises = [
			LFNoise0.ar(line),
			LFNoise1.ar(line),
			LFNoise2.ar(line)
		];
		var env = EnvGen.ar(Env([0, 1, 1, 0], [atk, sus, rel], 2));
		var out = SelectXFocus.ar(type, noises, focus, true) * env;
		^out.madd(mul, add)
	}
}


BGModOscEnv : UGen {

	*ar { arg freqFrom=100, freqTo=2, atk=1, sus=3, rel=4, type=0, focus=1, mul=1.0, add=0.0;
		var line = XLine.kr(freqFrom, freqTo, atk + sus + rel);
		var noises = [
			SinOsc.ar(line),
			Saw.ar(line),
			LFTri.ar(line)
		];
		var env = EnvGen.ar(Env([0, 1, 1, 0], [atk, sus, rel]));
		var out = SelectXFocus.ar(type, noises, focus, true) * env;
		^out.madd(mul, add)
	}
}

BGCrossPulse : UGen {

	*ar { arg sig=0.0, freq=500, dw=0, mul=1.0, add=0.0;
		var osc, verb, thres, out;
		thres = Lag.kr(Amplitude.kr(sig), 0.1);
		osc = Splay.ar(Pulse.ar(Array.series(10, freq, 5))) * thres;
		verb = Mix.ar(Array.fill(10,{ CombL.ar(osc, 0.05, rrand(0.02, 0.04), 10.rand) }));
		out = XFade2.ar(osc, verb, dw);
		^out.madd(mul, add)
	}
}

XO : UGen {

	*ar { arg numChannels, bufnum=0, rate=1.0, trigger=1.0, startPos=0.0, loop=0.0, doneAction=0, mul=1.0, add=0.0;
		var out = PlayBuf.ar(numChannels, bufnum, rate, trigger, startPos, loop, doneAction);
		^out.madd(mul, add)
	}

}


/*BGFreqShift : UGen {

	*ar { arg in=0.0, feedback=0.9, delay=0.1, shiftFreq=2000, shiftDens=0.1, mul=1.0, add=0.0;
		var sig, effect;
		sig = in;
		effect = sig + LocalIn.ar(2);
		effect = FreqShift.ar(effect, LFNoise2.ar(shiftDens, shiftFreq));
		effect = DelayC.ar(effect, delay, SinOsc.ar(1).range(0.1,0.2));
		LocalOut.ar(effect * feedback);
		^effect.madd(mul, add)
	}
}*/
