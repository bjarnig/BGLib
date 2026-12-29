Cenv : UGen {

}

CenvBrim : Cenv {
	*ar { arg a=0.1, d=0.75, s=2.0, r=2.0, amp=1.0, curve=6, par=10, doneAction=2;
		var curves = [curve, curve/3.0, curve/1.5, curve.neg];
    	var env = Env([0.0, 1.0, 0.1, 0.8, 0.0] * amp, [a, d, s, r], curves);
		var fo = Env([1.0, 1.0, 1.0, 0.5, 0.0], [a, d, s, r]);
		var out = EnvGen.ar(env, doneAction:doneAction) * LFPar.ar(Rand(par,par*2) *
		EnvGen.ar(fo)).range(EnvGen.ar(fo),1.0);
		^out
	}
}


CenvDrift : Cenv {
	*ar { arg a=1.0, d=2.0, s=4.0, r=4.0, amp=1.0, curve=2, par=10, doneAction=2;
		var curves = [curve, curve.neg, curve, curve.neg];
    	var env = Env([0.0,1.0,0.75,0.25,0.0] * amp, [a, d, s, r], curves);
		var fo = Env([1.0,1.0,0.8,0.6,0.0], [a, d, s, r]);
		var out = EnvGen.ar(env, doneAction:doneAction) * SinOsc.ar(Rand(par,par*2) *
		EnvGen.ar(fo)).range(EnvGen.ar(fo),1.0);
		^out
	}
}

/*

(

var a=1.0, d=2.0, s=4.0, r=4.0, amp=1.0,curve=2;

e = Env([0.0,1.0,0.75,0.25,0.0] * amp, [a,d,s,r], [curve, curve.neg, curve, curve.neg]);
f = Env([1.0,1.0,0.8,0.6,0.0], [a,d,s,r]);
e.plot;

NF(\swsc, {|freq=180,mfreqa=19,mfreqb=12,filtmod=10,filtfrom=100,filtto=900,bwmod=20,bwfrom=7,bwto=11,hpf=80,amp=1.4|
	HPF.ar(
		BBandStop.ar(Saw.ar(LFNoise1.ar([mfreqa,mfreqb]).range(freq,freq*2), 0.2).excess(
		SinOsc.ar( [freq + 6, freq + 4, freq + 2, freq + 8])),
		LFNoise1.ar([filtmod*1.2,filtmod*1.4,filtmod]).range(filtfrom,filtto),
		SinOsc.ar(bwmod).range(bwfrom,bwto)
	), hpf) * amp * (  EnvGen.ar(e,doneAction:2) * SinOsc.ar(Rand(10,25) * EnvGen.ar(f)).range(EnvGen.ar(f),1) );
}).play;

)

*/

/*(

SynthDef(\covities, {|rate=12,ffreq=0.5,fmin=400,fmax=1000,amp=0.15,freq=80,bw=12,hpf=40|
	var snd = HPF.ar(
        BBandStop.ar(
        LeastChange.ar(
            GravityGrid.ar(0,[freq/2,freq/4,freq,freq/16]),
            Saw.ar(freq)),
        LFNoise1.ar(ffreq).range(fmin,fmax), bw),
		hpf) * CenvDrift.ar();
	Out.ar(0,snd)
}).play;

)*/