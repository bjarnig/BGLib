MLF : UGen {

}

MGendy : MLF {
	*kr { arg freq=0.2, from=0.0, to=1.0, freqfrom=0.1, freqto=2.0, durscale=0.5, cps=12;
    	var mod = Gendy3.kr(freq:freq, durscale:durscale, initCPs:cps).range(freqfrom,freqto);
		var out = Gendy3.kr(freq:mod, durscale:durscale, initCPs:cps).range(from,to);
		^out
	}
}

MFm : MLF {
	*kr { arg freq=0.2, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
    	var mod = PMOsc.kr(freq).range(freqfrom,freqto);
		var out = Lag.kr(PMOsc.kr(mod, 60, 10).range(from,to), 0.05);
		^out
	}
}

MLFNoise0 : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise0.kr(from).range(freqfrom, freqto);
		var out = LFNoise0.kr(mod).range(from,to);
		^out
	}
}

MLFNoise1 : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise1.kr(from).range(freqfrom, freqto);
		var out = LFNoise1.kr(mod).range(from,to);
		^out
	}
}

MLFNoise2 : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise2.kr(from).range(freqfrom, freqto);
		var out = LFNoise2.kr(mod).range(from,to);
		^out
	}
}

MLFDClipNoise : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFDClipNoise.kr(from).range(freqfrom, freqto);
		var out = LFDClipNoise.kr(mod).range(from,to);
		^out
	}
}

MDust : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise1.kr(from).range(freqfrom, freqto);
		var out = Dust.kr(mod).range(from,to);
		^out
	}
}

MSinOsc : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = SinOsc.kr(from).range(freqfrom, freqto);
		var out = SinOsc.kr(mod).range(from,to);
		^out
	}
}

MBlip : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = SinOsc.kr(from).range(freqfrom, freqto);
		var out = Blip.kr(mod,150).fold2(SinOsc.kr(freq*0.5)).range(from,to);
		^out
	}
}

MGbman : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise1.kr(from).range(freqfrom, freqto);
		var out = A2K.kr( GbmanL.ar(mod).range(from,to) );
		^out
	}
}

MStandard : MLF {
	*kr { arg freq=1.0, freqfrom=0.1, freqto=2.0, from=0.0, to=1.0;
		var mod = LFNoise1.kr(from).range(freqfrom, freqto);
		var out = A2K.kr( StandardL.ar(mod).range(from,to) );
		^out
	}
}

