
// Foil, Lye, Marble, Slate, Palau, Dinocap, Furan, Graphene, Bromate, Zircon, Dagal, Inerton, Nanite, Thaum, Atium, Kevlar.

Foil : UGen {
	*ar { arg rate=10, trig=0.5, a = 8, b = 3, mul=1.0, add=0.0;
		var out, min=0.1, max=0.2, sd = SampleDur.ir;
		var trigger, seq, freq;
		trigger = Impulse.kr(trig);
		seq = Dseq([ Dbrown(rate * 0.1, rate, rate * 0.1, rate * 1.6), Dwhite(rate * 0.1, rate, 8)], inf);
		freq = Demand.kr(trigger, 0, seq);
		out = HPF.ar(DemandEnvGen.ar(
			Dseq([min, min.neg, [max.neg, max]], inf),
			Dseq([sd * a, sd * b], inf)
		).fold2(SinOsc.ar([freq, freq*0.5])), 20) * 0.23;
		^out.madd(mul, add)
	}
}

Lye : UGen {
	*ar { arg trig = 0.5, mod=80, rateFrom=1, rateTo=16, mul=1.0, add=0.0;
		var seq, freq, trigger, out;
		trigger = Impulse.kr(trig);
		seq = Diwhite(rateFrom, rateTo, inf).midicps;
		freq = Demand.kr(trigger, 0, seq);
		out = HPF.ar(SinOsc.ar(LFCub.kr([freq, freq/2], 0, mod * 0.5, mod), 0, 0.06), 40) * 0.7;
		^out.madd(mul, add)
	}
}

Marble : UGen {
	*ar { arg freq=80, step=100, mod=15, harms=60, modFreq=1, modFreq2=0.01, fold=0.2, bw=7, filtFrom=50, filtTo=8000, mul=1.0, add=0.0;
		var out, count = 6;
		var son = Splay.ar ( HPF.ar(BlipX.ar(Array.series(count, freq, step), mod, harms), LFNoise2.ar(modFreq * 8).range(80,130))) * 0.8;
		var fm = LFNoise1.ar(Gbman2DC.ar(modFreq2).range(modFreq2, GbmanN.ar(modFreq2).range(modFreq*0.1, modFreq*0.6))).exprange(filtFrom, filtTo);
		son = BBandStop.ar(son, fm, bw);
		out = son.fold2(GbmanL.ar(modFreq).range(fold,fold*2));
		^out.madd(mul, add);
	}
}

Slate : UGen {
	*ar { arg from=100, to=8000, mul=1.0, add=0.0;
	var out = HPF.ar(LFDNoise0.ar(LFNoise2.ar([from * 0.01, from * 0.02]).range(from,to).min(to).max(from)) * 0.2, LFNoise2.ar(from * 0.1).range(from*0.01,to).min(from*0.01).max(to));
		out = BPeakEQ.ar(out, 19000, 8, -30, 4);
		^out.madd(mul, add)
	}
}

Palau : UGen {
	*ar { arg factor=0.25, trig = 2, modFreq = 10, modFrom = 5, modTo = 15, from = 1, to = 20, mul=1.0, add=0.0;
		var out, size = 3, sd = SampleDur.ir * factor;
		var trigger, seq, freq;
		trigger = Impulse.kr(trig);
		seq = Dbrown(modFrom, modTo, 3, inf);
		freq = Demand.kr(trigger, 0, seq);
		out = DemandEnvGen.ar(
			Dseq([1, [-1, 0.5]], inf),
			Dseq(Array.rand(size,from,to), inf) * sd
		).mod(SinOsc.ar( freq )	) * 0.2;
		^out.madd(mul, add)
	}
}

Furan : UGen {
	*ar { arg freq=17, modFreq=0.1, filtFrom=100, filtTo=800, rq=0.1, mul=1.0, add=0.0;
		var out = RLPF.ar(Saw.ar([freq, freq*1.5], 0.5), LFNoise1.kr(freq* 0.001).range(filtFrom, filtTo), rq).fold2(LFNoise1.ar(modFreq)) * 0.35;
		^out.madd(mul, add)
	}
}

Graphene : UGen {
	*ar { arg freqFrom=1, freqTo=20, dur=2, fm=2800, harm=15, mul=1.0, add=0.0;
		var out = Splay.ar(Blip.ar(LFCub.kr([Line.ar(freqFrom,freqTo*1.1, dur), Line.ar(freqFrom,freqTo,dur*2)], 0, fm*0.9786, fm), harm, XLine.ar(0.0001, 0.06, dur)));
		^out.madd(mul, add)
	}
}

Bromate : UGen {
	*ar { arg freq=100, modFreq=2.1, mul=1.0, add=0.0;
		var saw = LeastChange.ar(GbmanL.ar(freq, freq * 1.3).clip(LFNoise2.ar([modFreq, modFreq*1.1])), GbmanL.ar(freq*1.3));
		var band = BBandStop.ar(saw, LFNoise2.kr(freq/100, freq, freq * 4), 10);
		var out = Splay.ar(LPF.ar(HPF.ar(band, 110), 15000)) * 0.25;
		^out.madd(mul, add)
	}
}

Dinocap : UGen {
	*ar { arg freq = 90, modFreq=0.1, modFrom=0.5, modTo=2.5, mul=1.0, add=0.0;
		var diff = freq + (freq * 0.5);
		var relb = GbmanL.ar(modFreq).range(modFrom, modTo);
		var diffb = relb + (relb * 1.75);
		var modulator = LFPar.ar(0.02);
		var out = SinOsc.ar(LFCub.kr([freq + (freq * 0.5), freq], 0, diff * 3, freq *
		(freq*modulator.range(0.4,0.44))), 0, modulator.range(0.02, 0.0) ) +
		SinOsc.ar(LFCub.kr([relb + (relb * 0.5), relb], 0, diffb * 10, relb * relb), 0, 0.03) * 0.8;
		out = HPF.ar(out, 25);
		^out.madd(mul, add)
	}
}

Zircon : UGen {
	*ar { arg freqFrom=1.01, freqTo=1.5, modFreq=2, lpf=12000, filtFrom=100, filtTo=300, bw=6, mul=1.0, add=0.0;
		var snd = LPF.ar(Crackle.ar(LFNoise2.ar(modFreq).range(freqFrom, freqTo), 0.5), lpf);
		var out = BBandStop.ar(HPF.ar(snd,30), StandardL.ar(modFreq*0.2).range(filtFrom,filtTo),bw);
		out = LPF.ar(out, LFNoise2.ar([0.05, 0.06]).range(10000, 15000));
		^out.madd(mul, add)
	}
}

Inerton : UGen {
	*ar { arg trig=8, modFreq=600, harm=10000, rate=10, fm=1600, bw=5, dur=2, mul=1.0, add=0.0;
		var seq = Dseq([ Dbrown(rate*0.1, rate*2, rate*0.2, rate * 1.6), Dwhite(rate*0.1, rate*2, 8)], inf);
		var freq = Demand.kr(Impulse.kr(trig), 0, seq);
		var blip = Blip.ar(LFPar.kr([freq, freq*2], 0, fm*0.9, fm), harm, XLine.ar(0.01, 0.08, dur)).wrap2(LFSaw.ar(modFreq));
		var out = BBandStop.ar(blip, GbmanL.ar(0.1).range(fm*0.1,fm), bw) * 0.9;
		^out.madd(mul, add)
	}
}

Dagal : UGen {
	*ar { arg freq=50, trig=0.5, rate=10, modFreq=0.05, resFrom=0.82, resTo=1.001, lpf=600, hpfFrom=100, hpfTo=200, mul=1.0, add=0.0;
		var seq = Dseq([ Dbrown(rate*0.1, rate, rate*0.2, rate*1.6), Dwhite(rate*0.1, rate, 8)], inf);
		var freqRate = Demand.kr(Impulse.kr(trig), 0, seq);
		var snd = DFM1.ar(SinOsc.ar([freq*0.8,freq],0,0.1),lpf,SinOsc.kr(modFreq).range(resFrom,resTo),1,0,0.002,0.8);
		var out = HPF.ar(snd, SinOsc.ar(freqRate).range(hpfFrom,hpfTo)) * 1.4;
		^out.madd(mul, add)
	}
}

Nanite : UGen {
	*ar { arg freq=9, ch=0.3, hip=50, lop=6000, surface=0.0001, freqShift=0, modFreq=1, mul=1.0, add=0.0;
		var signal, out;
		signal = FitzHughNagumo.ar(Impulse.kr(LFNoise1.kr([modFreq,modFreq*2],freq/5,freq)), surface.linlin(0.0, 1.0,0.0001,0.4), ch.linlin(0.0,1.0,0.0001,0.4), ch.linlin(0.0, 1.0, 0.01, 3),surface.linlin(0.0, 1.0, 0.01, 4),SinOsc.kr(20*modFreq,0,0.7), SinOsc.kr(21*modFreq,0,0.8)) * 0.2;
		signal = FreqShift.ar(signal, [freqShift, freqShift*2]);
		out = LPF.ar(BHiPass4.ar(signal * 0.3, hip), lop);
		out = BPeakEQ.ar(out, 8470, 1, -12);
		^out.madd(mul, add)
	}
}

Thaum : UGen {
	*ar { arg freq=60, modFreq=8, lag=0.1, index=6000, mul=1.0, add=0.0;
		var out = HPF.ar(PMOsc.ar(freq, Lag.ar(LFDClipNoise.ar(modFreq).range(2,16), lag), [index*1.3, index]).fold2(SinOsc.ar(freq)), 400) * 0.2;
		^out.madd(mul, add)
	}
}

Atium : UGen {
	*ar { arg freq=20, modFreq=0.1, feedb=1.3, filtFrom=80, filtTo=500, bw=9, mul=1.0, add=0.0;
		var noise = LFNoise2.ar(0.001).range(freq, freq + (freq * 0.1));
		var modPath = LFNoise2.ar(0.1).range(modFreq,modFreq*1.3);
		var snd = HPF.ar(SinOscFB.ar(noise*2, feedb).clip(SinOsc.ar([modPath, modPath*2])), 80) * 0.4;
		var out = BBandStop.ar(snd, GbmanL.ar([modFreq,modFreq*2]).range(filtFrom, filtTo), bw) * Logistic.ar(freq*0.1, freq*0.01).range(0.1, 1.1);
		^out.madd(mul, add)
	}
}

Kevlar : UGen {
	*ar { arg a = 9, b = 5, min=0.1, max=0.3, modFreq=0.01, lpf=2000, mul=1.0, add=0.0;
		var sd = SampleDur.ir;
		var snd = DemandEnvGen.ar( Dseq([min, min.neg, [max.neg, max]], inf), Dseq([sd * a, sd * b], inf)
		).fold2(SinOsc.ar([modFreq, modFreq * 1.2])) * 0.2;
		var out = LPF.ar(snd, lpf);
		^out.madd(mul, add)
	}
}

Seed : UGen {
	*ar { arg seed=0, fold=24, freq=600, rate=1, mul=1.0, add=0.0;
		var out = Splay.ar(BBandStop.ar(PlayBuf.ar(1, seed, rate, loop:1).fold2(SinOsc.ar( [fold,fold-1] )), freq, 10)) * 3;
		out = HPF.ar(out, LFNoise2.ar(0.3).range(70,100));
		^out.madd(mul, add)
	}
}

SeedLine : UGen {
	*ar { arg seed=0, fold=24, duration=120, freq=600, mul=1.0, add=0.0;
		var change = Line.kr(fold, fold * 1.2, duration);
		var change2 = Line.kr(freq, freq*0.5, duration);
		var out = Splay.ar(BBandStop.ar(PlayBuf.ar(1, seed).fold2(SinOsc.ar( [change,change-1] )), change2, 10)) * 1.5;
		^out.madd(mul, add)
	}
}

DemandShape : UGen {
	*ar { arg level, dur=1.1, mul=1.0, add=0.0;
		var out = DemandEnvGen.ar(level, SampleDur.ir * dur, 1, 0, 1, Impulse.ar([10, 40])) * 0.023;
		^out.madd(mul, add)
	}
}
