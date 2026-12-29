EPCPost {

	classvar lmSynth, lmFunc, activeSynth;

	*activate
	{   |numChannels = 2|

		fork
		{
			lmFunc =
			{
				//{
					activeSynth =
						Synth(\stageLimiter,
						[\in, 0, \amp, 1.0],
							target: RootNode(Server.default),
							addAction: \addToTail
						);

				//}.defer(0.01);

				//Server.default.sync;

				MIDIFunc.cc({|val| val.postln; activeSynth.set(\amp, val.linlin(0.0,127.0, 0.0,1.0))}, 0)
			};

			lmSynth = SynthDef(\stageLimiter,
			{   arg in = 0, amp = 1.0;
				var input = In.ar(in, 2);
				input = Select.ar(CheckBadValues.ar(input, 0, 0), [input, DC.ar(0), DC.ar(0), input]);
					ReplaceOut.ar(0, LPF.ar(Limiter.ar(input, amp))) ;
			}).add;

			Server.default.sync;
			lmFunc.value;
			CmdPeriod.add(lmFunc);

			"EPCPost active".postln;
		}
	}

	*deactivate
	{
		activeSynth.free;
		CmdPeriod.remove(lmFunc);
		"EPCPost inactive...".postln;
	}
}