BEdge { }

BNode { }

BGraph {

	snapshot {|src,item|

		(" ** add node:"+src).postln;
		^ BNode()
	}

	run {|hpb|

		(" ** activating the graph").postln;

		Tdef("averse-state-ax", {

			var mo = MIDIOut.newByName("IAC Driver", "BG.Virtual"); Server.default.sync;

			"** activate node: GRutile".postln;

			NF('softbass', {
				DFM1.ar(SinOsc.ar([80,90] * 1.1,0,0.1), 2400, SinOsc.kr(0.1).range(0.92,1.0135),1,0,0.001,0.7)}
			).play(out:2);

			Pfindur(6, Pbind(
				\instrument, \hpsimple,
				\buf, Plazy { Pseq(hpb["c"].scramble,inf) },
				\dur, Pseq([
					Pbrown(0.04,0.08,0.001,16),
					Pbrown(0.01,0.02,0.05,32),
					Pbrown(0.2,1.4,0.05,4)
				],inf),
				\amp, 0.8
			)).play;

			"** activate node: GGalena".postln;

			0.1.wait;

			Pdef(\struct, Pbind(\midinote, Pseq(Array.series(21,2,1).scramble), \dur, Pwhite(0.2, 0.8), \midiout, mo, \type, \midi)).play;

			8.wait;

			"** activate node: GDechlor".postln;

			NF('softbass', {
				DFM1.ar(SinOsc.ar([80,90] * 1.1,0,0.1), 2100, SinOsc.kr(0.1).range(0.92,1.0135),1,0,0.001,0.7)}
			).play(out:2);

			Pfindur(5, Pbind(
				\instrument, \hpsimple,
				\buf, Plazy { Pseq(hpb["c"].scramble,inf) },
				\dur, Pseq([
					Pbrown(0.04,0.08,0.001,16),
					Pbrown(0.01,0.02,0.05,32),
					Pbrown(0.2,1.4,0.05,4)
				],inf),
				\amp, 0.8
			)).play;

			8.wait;

			"** activate node: GCitrine".postln;

			Pdef(\struct, Pbind(\midinote, 0, \dur, Pseq([1]), \midiout, mo, \type, \midi)).play;

			NF('softbass', {
					DFM1.ar(SinOsc.ar([80,90] * 1.1,0,0.1), 2100, SinOsc.kr(0.1).range(0.92,1.0135),1,0,0.001,0.7) * Line.ar(1.0,0.0,1)}
			).play(out:2);

			4.wait; "** activate node: GLitharge".postln;

		}).play;
	}

	prime {|run=true, hpb|

		(" ** reorder graph: prime").postln;

		Tdef("averse-state-b", {

			var mo = MIDIOut.newByName("IAC Driver", "BG.Virtual"); Server.default.sync;

			"** activate node: GMarble".postln;

			// size start step
			Pdef(\struct, Pbind(\midinote, Pseq(Array.series(20,24,1).scramble), \dur, Pwhite(8, 12), \midiout, mo, \type, \midi,
				\qwerty, Pfunc{ "** activate node: GRaite".postln; 1}
			)).play;

			NF('softbass', {
				DFM1.ar(SinOsc.ar([82,89],0,0.1), 2700, SinOsc.kr(0.1).range(0.92,1.0135),1,0,0.001,0.7)}
			).play(out:2);

			// 5.do {

			Pfindur(10, Pbind(
				\instrument, \hpsimple,
				\buf, Plazy { Pseq(hpb["b"] ++ hpb["c"].scramble,inf) },
				\dur, Pseq([
					Pbrown(0.02,0.04,0.001,16),
					Pbrown(0.01,0.1,0.05,32),
					Pbrown(0.1,0.4,0.05,16)
					] * rrand(0.8,1.2),inf),
				\amp, 0.8
			)).play;

			 "** activate node: GFio".postln;
			2.wait;
			 "** activate node: GMaya".postln;
			3.wait;
			 "** activate node: GMarble".postln;
			2.wait;
			"** activate node: GClame".postln;
			3.wait;
			"** activate node: GMarin".postln;
			5.wait;

			NF('softbass', {
				DFM1.ar(SinOsc.ar([82,87],0,0.1), 800, LFNoise0.kr(0.6).range(0.97,1.0235),1,0,0.001,0.7) * Line.ar(1.0,0.0,8) }
			).play;

			Pdef(\struct, Pbind(\midinote, Pseq(Array.series(20,24,1).scramble), \dur, Pwhite(0.8, 1.2), \midiout, mo, \type, \midi)).play;

			Pfindur(10, Pbind(
				\instrument, \hpsimple,
				\buf, Pseq([ Plazy { Pdup(Pseq([1,2,3],1), Pseq( (~hpb["b"] ++ hpb["d"] ++ hpb["c"]).scramble ,inf)) }], inf),
				\dur, Pseq([
					Pbrown(0.02,0.08,0.001,16),
					Pbrown(0.01,0.4,0.05,32),
					Pbrown(0.1,0.3,0.05,16)
				]*10,inf),
				\amp, 0.8
			)).play;

			"** activate node: GFio".postln;
			2.wait;
			 "** activate node: GClame".postln;
			3.wait;
			 "** activate node: GMarin".postln;
			2.wait;
			"** activate node: GMaya".postln;
			3.wait;
			"** activate node: GMarble".postln;
			2.wait;

			Pdef(\struct, Pbind(\midinote, 0, \dur, Pseq([1]), \midiout, mo, \type, \midi)).play;

		}).play;
	}

	relate {|a,b,distance|

		(" ** created edge from:" + a + " to:" + b + "(" + distance + ")").postln;
		^ BEdge();
	}

	network {|name|

		Routine {

			(" ** restoring network:" + name ).postln;
			(" ").postln;

			[
			" add: GChalk",
			" add: GDechlor",
			" add: GEthyl",
			" add: GFlint",
			" add: GLitharge",
			" add: GNitrate",
			" add: GOpal",
			" add: GPearl",
			" add: GPyro",
			" add: GTrona",
			" add: GBeryl",
			" add: GCitrine",
			" add: GGalena",
			" add: GKernite",
			" add: GPeridot",
			" add: GRutile",
			" add: GSpinel",
			" add: GZic"
			].do{|text|
				rrand(0.1.rand, 0.15).wait;
				text.postln;
			};

			(" ").postln;
			(" ** network" + name + "has been loaded").postln;

		}.play;
	}

	onsetsFast {|run=true,hpb, nf|

		var sb, analcount = 0, sectioncount = 0, compare = 40, mo;

		Routine {

			sb = Buffer.alloc(Server.default, 512);
			mo = MIDIOut.newByName("IAC Driver", "BG.Virtual");
			Server.default.sync;

			// Receive the onset events
			OSCresponder(Server.default.addr,'/tr',{ arg time,responder,msg;

				if(analcount > compare, {

					compare = rrand(70,110);

					if(sectioncount == 5, {

						Pdef(\struct, Pbind(\midinote, 0, \dur, Pseq([1]), \midiout, mo, \type, \midi)).play;

						NF(\leaf, {|sdm=0.1, repeats=2, from=1, to=20, mod=40, amp=1.0|
					var sd = SampleDur.ir * sdm, mf=0.3;

					BBandStop.ar(DemandEnvGen.ar(
						Dseq([Dseries(-1.0, [0.04,0.09], 30)], inf),
						Dseq([
							Dwhite(from, to, repeats),
							Dwhite(from/1.5, to*3, repeats)
						], inf) * sd
				).clip(SinOsc.ar(mod)) * mf * amp, LFNoise1.ar(0.7).range(800,3000), 6)
							* Line.kr(1.0,0.0,1);
				});
			});

			if(sectioncount == 4, {

				"** activate node: GGalena".postln;

				Pdef(\struct, Pbind(\midinote, Pseq(Array.series(10,100,1).scramble), \dur, Pwhite(8, 12), \midiout, mo, \type, \midi)).play;

				Pfindur(5, Pbind(
					\instrument, \hpsimple,
					\buf, Pseq(hpb["h"].scramble,inf),
					\dur, (Pbjorklund2(Pseq([5,4,7,2], inf), 14, inf) / rrand(12,20)),
					\amp, Pseq([Pseq([0.4,1.0],17), Pseq([0.0,0.0],9), 1],inf) * 1.2,
				)).play;

				sectioncount = 5;
			});

			if(sectioncount == 3, {

				"** activate node: GCitrine".postln;

				Pdef(\struct, Pbind(\midinote, Pseq(Array.series(10,100,1).scramble), \dur, Pwhite(8, 12), \midiout, mo, \type, \midi)).play;

				Pfindur(5, Pbind(
					\instrument, \hpsimple,
					\buf, Pseq(hpb["b"],inf),
					\dec, 0.2,
					\dur, Pseq([Pfsm( [[0], 0.1, [0, 1], 0.06, [2,3], 0.14, [0, 2], 0.08, [0]], 4), Pwhite(0.1,0.4,4).trace],inf),
					\amp, Prand([0.1,1,0.2,1,1,0.1],inf) * 2,
				)).play;

				sectioncount = 4;
			});

			if(sectioncount == 2, {

				"** activate node: GRutile".postln;

				Pfindur(4, Pbind(
					\instrument, \hpsimple,
					\buf, Pseq( (hpb["b"] ++ hpb["c"]).scramble ,inf),
					\dur, Pseq([
						Penv([0.01,0.2,0.01,0.8,0.01], [2,3,4,5])
						],inf),
					\amp, 0.8
				)).play;

				sectioncount = 3;
			});

			if(sectioncount == 1, {

				"** activate node: GLitharge".postln;

				Pdef(\struct, Pbind(\midinote, Pseq(Array.series(23,77,1).scramble), \dur, Pwhite(8, 12), \midiout, mo, \type, \midi)).play;

				Pfindur(5, Pbind(
					\instrument, \hpsimple,
					\buf, Pseq((hpb["c"] ++ hpb["d"]).scramble ,inf),
					\dur, Pseq([
						Pseg(Pwhite(0.1,0.2),Pseq([1,5]),\linear),
						Pseg(Pwhite(0.2,0.05),Pseq([5,1]),\linear)
					],inf),
					\rel, 0.01,
					\amp, Pseq([0.1, 0.2, 0.3, 0.4,
						Pdup(2, Pbeta(0.2,1,1,1,6)),
						Pdup(4, Pbeta(0.6,1,1,1,18)),
						Pseq([0],4) ],inf) * 1.5,
				)).play;

				sectioncount = 2;
			});

			if(sectioncount == 0, {

				"** activate node: GDechlor".postln;

				Pfindur(4, Pbind(
					\instrument, \hpsimple,
					\buf, Pseq(hpb["c"],inf),
					\dur, Pseq([
						Pbrown(0.02,0.04,0.001,16),
						Pbrown(0.01,0.2,0.05,32),
						Pbrown(0.1,0.4,0.05,14)
					],inf),
				    \amp, 0.8,
					\rate, 1.1)
				).play;

				sectioncount = 1;
			});

			analcount = 0;
	},{
		analcount = analcount + 1;
	})

}).add;

analcount = 0;

{
	var snd, chain, onsets, bleeps, trigger;
	snd = HPF.ar(NF(\leaf).ar,100);
	chain = FFT(sb, snd);
	onsets = Onsets.kr(chain, 0.3, \complex);
	trigger= SendTrig.kr(onsets);
	bleeps = SinOsc.ar(880, 0, EnvGen.kr(Env.perc(0.001, 0.1, 0.2), onsets));
	Out.ar(0, snd);
}.play;

			}.play;


	}

}
