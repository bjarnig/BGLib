

Ambspat : UGen {
	*ar { arg channels=8, in=0.0, azimuth=0, elevation=0, orientation=0.5, mul=1.0, add=0.0;
		var out, ambw, ambx, amby, ambz;
		#ambw, ambx, amby, ambz = PanB.ar(in, azimuth, elevation);
        out = DecodeB2.ar(channels, ambw, ambx, amby, orientation);
		^out.madd(mul, add)
	}
}

Vbspat : UGen {
	*ar { arg channels=8, in=0.0, buf=0, azimuth=0, elevation=1, spread=10, mul=1.0, add=0.0;
		var out = VBAP.ar(channels, in, buf, azimuth, elevation, spread);
		^out.madd(mul, add)
	}
}

Panspat : UGen {
	*ar { arg channels=8, in=0.0, pos=0.0, level=1.0, width=2.0, orientation=0.5, mul=1.0, add=0.0;
		var out = PanAz.ar(channels, in, pos, level, width, orientation);
		^out.madd(mul, add)
	}
}

// TEMP Ljubana



GritNoise : UGen {
	*ar { arg rate=10, mul=1.0, add=0.0;
		var out = DemandEnvGen.ar(
		Dseq([-1, 0.1,  Dwhite(-0.1, 0.1, 5), Dwhite(-0.2, 0.2, 5)], inf),
		SampleDur.ir * Array.rand(2, 0.3, 1.2), 1, 0,  1, Impulse.ar([rate, rate*4])) * 0.5;
		^out.madd(mul, add)
	}
}

XPulse : UGen {
	*ar {arg freq, mul=1.0, add=0.0;
		var out = Oregonator.ar(Impulse.kr(freq), 0.002, 0.02, 0.02, 0.2, initx:0.3, inity:0.8.neg, initz:0.8) * 0.1;
		^out.madd(mul, add)
	}
}

Electric : UGen {
	*ar {arg freq=10, rate=12,bfmin=400,bfmax=1000,amp=0.6,bw=12,hpf=40, mul=1.0, add=0.0;
		var out = BPeakEQ.ar( HPF.ar(
		Splay.ar(BBandStop.ar(LeastChange.ar(
			GravityGrid.ar(0, Array.fill(4, { freq * rrand(0.25,1.2) }) ),
				LoFM.ar(freq)), LFNoise1.ar(0.1).range(bfmin,bfmax), bw)),
		hpf), 60, 2, -8);
		^out.madd(mul, add)
	}
}

