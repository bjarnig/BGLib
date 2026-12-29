
BPulse : UGen {
	*ar { arg hifrom=4,hito=10,hirate=1,hifreq=100,hires=0.2,hiamp=290,lorate=20,
    	lofreq=6000,lores=0.01,loamp=150, mul=1.0, add=0.0;
		var out = PanAz.ar(8,
        	BBandPass.ar(Impulse.ar(
        	LFNoise1.ar(hirate).range(hifrom,hito)) * 0.1, hifreq, hires, hiamp) +
        	BBandPass.ar(Impulse.ar(lorate) * 0.5, lofreq, lores, loamp),
        LFNoise1.ar(Line.kr(4,10,25)).range(-1,1)
        );
		^out.madd(mul, add)
	}
}

