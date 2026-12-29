EPCGrit {

	*curve {|process, times=200, freq=60, amp=0.4, dur = 0.25, durRand = 0.3|

		var numChannels = 4;
		var channelOffset = 0;
		var thisDur;
		var eventDur = Env([0.01,0.15,0.03], [0.5,0.5]);

		Tdef(\grlopp1, {

			times.do {|i|

				thisDur = dur + durRand.rand;
				Server.default.bind({ Synth("syngrain", [
					out:channelOffset + numChannels.rand, dur: thisDur, freq: rrand(freq,freq+1.0), amp:amp ]) });
				eventDur[i/100].wait;
			};

			Synth("syngrain", [ out:channelOffset + numChannels.rand, dur: rrand(3,5),
			freq: rrand(freq,freq+1.0), amp:amp ])

		}).play;
	}

	*plane {|env, times=200, freq=30, amp=0.4, dur = 0.35, durRand = 0.5|

		var numChannels = 4;
		var channelOffset = 4;
		var thisDur;
		var eventDur = Env([0.1,0.05,0.13], [0.5,0.5]);

		Tdef(\grlopp2, {

			times.do {|i|

				thisDur = dur + durRand.rand;
				Server.default.bind({ Synth("syngrain2", [ out:channelOffset + numChannels.rand,
					dur: thisDur, freq: rrand(freq,freq+1.0), amp:amp ]) });
				eventDur[i/100].wait;
			}

		}).play;

	}

}