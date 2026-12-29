
Kite : UGen {
	*ar { arg dur=0.2, samples=40, mod=0.8, band=600, mul=1.0, add=0.0;
		var sd = SampleDur.ir * dur;
		var signal = DemandEnvGen.ar(
			Dseq([-0.1, 0.1], inf),
			Dseq([sd * samples/4, sd * samples/2, sd * Dwhite(samples * 1.5, samples * 2.25, inf)], inf)
		) ! 2 * LFDNoise1.ar(mod).range(0.5, 1.2);
		var out = BBandStop.ar(signal, LFDNoise1.ar(mod).range([band, band * 1.2], [band*2, band * 2.4]), 3)  * 1.2;
		^out.madd(mul, add)
	}
}

Triquetra : UGen {
	*ar { arg freq=50, freqb=0.2, lop=18000, hip=20, lopVol=0.5, hipVol=0.5, surface=0.2,
	envTime=1, envShape=1, entropy=14, mul=1.0, add=0.0;
	var signal, out;
	signal = FitzHughNagumo.ar(Impulse.kr(LFNoise1.kr([1,2],freq/5,freq)), surface.linlin(0.0, 1.0,0.0001,0.4), freqb.linlin(0.0,1.0,0.0001,0.4),
	freqb.linlin(0.0, 1.0, 0.01, 3),surface.linlin(0.0, 1.0, 0.01, 4),SinOsc.kr(20,0,0.7), SinOsc.kr(21,0,0.8)) * 0.1;
	signal = BLowPass4.ar(signal, lop, 0.25, mul:lopVol) + BHiPass4.ar(signal, hip, 0.25, mul:hipVol);
	out = BHiPass4.ar(signal * 0.2, hip);
	^out.madd(mul, add)
	}
}

Vesica : UGen {
	*ar { arg freq=50, ch=0.2, lop=18000, hip=20, lopVol=0.5, hipVol=0.5, surface=0.2,
	envTime=1, envShape=1, entropy=14, mul=1.0, add=0.0;
	var signal, out;
	signal = FitzHughNagumo.ar(Impulse.kr(LFNoise1.kr([1,2],freq/5,freq)), surface.linlin(0.0, 1.0,0.0001,0.4), ch.linlin(0.0,1.0,0.0001,0.4),
	ch.linlin(0.0, 1.0, 0.01, 3),surface.linlin(0.0, 1.0, 0.01, 4),SinOsc.kr(20,0,0.7), SinOsc.kr(21,0,0.8)) * 0.1;
	signal = BLowPass4.ar(signal, lop, 0.25, mul:lopVol) + BHiPass4.ar(signal, hip, 0.25, mul:hipVol);
	out = LPF.ar(BHiPass4.ar(signal * 0.2, hip), 16000);
	^out.madd(mul, add)
	}
}


LoFM : UGen {
	*ar { arg freq=30, mul=1.0, add=0.0;
	var out = PMOsc.ar(freq, LFDClipNoise.ar().range(50,100), 1);
	^out.madd(mul, add)
	}
}

DemWhite : UGen {
	// reset: rates restarting the sequence; eq: BPeakEQ frequency, nil for none
	*ar { arg scale=1.1, amp=0.08, mul=1.0, add=0.0, reset=#[10, 40], eq, eqrs=4, eqdb= -6;
		var out = DemandEnvGen.ar(
		Dseq([-1, 0.1,  Dwhite(-0.1, 0.1, 5), Dwhite(-0.2, 0.2, 5)], inf),
		SampleDur.ir * scale, 1, 0,  1, Impulse.ar(reset)) * amp;
		if(eq.notNil, { out = BPeakEQ.ar(out, eq, eqrs, eqdb) });
		^out.madd(mul, add)
	}
}

// sine with an LFCub on its frequency: center +/- depth
CubFM : UGen {
	*ar { arg freq=30, depth=100, center=400, mul=1.0, add=0.0;
		^SinOsc.ar(LFCub.kr(freq, 0, depth, center)).madd(mul, add)
	}
}

// percussive grains over low sines and noise bands at rate * bands; atk and rel are in periods
Golum : UGen {
	*ar { arg rate=20, atk=0.88, rel=0.2, bands=8, bw=0.2, hpf=40, mul=1.0, add=0.0;
		var trig = (Impulse.ar(rate) * 0.8) + (Dust.ar(rate) * 0.2);
		var env = EnvGen.ar(Env.perc(atk, rel, 1, 4), trig, 1, 0, 1/rate);
		var out = SinOsc.ar([rate/3, rate], 0, env * 0.5) + BPF.ar(PinkNoise.ar(env), rate * bands, bw);
		^HPF.ar(out, hpf).madd(mul, add)
	}
}


BlipX : UGen {
	*ar { arg freq=60, mod=6, harms=150, mul=1.0, add=0.0;
		var blip = Blip.ar([1, 1.1, 1.2, 1.3] * freq, harms);
		var out = Splay.ar (HPF.ar(blip.fold2(SinOsc.ar(mod * [1,1.5,2,2.5])), 30));
		^out.madd(mul, add)
	}

}

LFDorm : UGen {
	*ar { arg freq=0.2, from=0.5, to=5, min=0.05, max=1.3, mul=1.0, add=0.0;
		var out = LFNoise2.ar(LFPulse.ar(freq).range(from, to)).exprange(min, max).min(max*1.5);
		^out.madd(mul, add)
	}
}

Lemniscate : UGen {
	*ar { arg freq=2000, modFreq=6, feedb=0.01, mul=1.0, add=0.0;
		var noise = LFNoise1.ar(0.001).range(freq, freq + (freq * 0.1));
		var out = SinOscFB.ar(noise*2, feedb).fold2(SinOsc.ar([modFreq, modFreq/1.2])) * 0.02;
		^out.madd(mul, add)
	}
}

Carme : UGen {
	*ar { arg freq=60, mul=1.0, add=0.0;
		var noise = LFNoise1.ar(0.001).range(freq, freq + (freq * 0.1));
		var osc = SinOsc.ar([noise, noise * 1.04], 0,0.1);
		var out = DFM1.ar(osc,1600,SinOsc.kr(0.001).range(0.92,1.0135),1,0,0.005,0.7);
		^out.madd(mul, add)
	}
}

Aboutir : UGen {
	*ar { arg buf, start=0, mul=1.0, add=0.0;
		var out = PlayBuf.ar(2, buf, 1, startPos: BufFrames.kr(buf) * start, loop:1 );
		^out.madd(mul, add)
	}
}

Vblip : UGen {
	*ar {arg freq = 4000, lpf=800, mul=1.0, add=0.0;
		var out = RLPF.ar(Blip.ar( LFNoise2.ar([0.1, 0.15]).range(freq, freq*1.1)), lpf);
		^out.madd(mul, add)
	}
}
