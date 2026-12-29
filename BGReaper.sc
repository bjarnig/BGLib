// REAPER as a mixer over OSC; tracks, fx and params count from 1, track 0 is the master
BGReaper {

	classvar <>addr;

	*initClass { addr = NetAddr("127.0.0.1", 8000) }

	*send {|path ...args| addr.sendMsg("/" ++ path, *args) }

	// fader position 0 to 1, where 0.716 is 0 dB
	*vol {|track, val| this.send("track/%/volume".format(track), val.asFloat) }

	*db {|track, db| this.send("track/%/volume/db".format(track), db.asFloat) }

	// -1 to 1
	*pan {|track, pos| this.send("track/%/pan".format(track), pos.linlin(-1, 1, 0.0, 1.0)) }

	*mute {|track, flag=true| this.send("track/%/mute".format(track), flag.binaryValue) }

	*solo {|track, flag=true| this.send("track/%/solo".format(track), flag.binaryValue) }

	// plugin parameter, 0 to 1
	*param {|track, fx, param, val|
		this.send("track/%/fx/%/fxparam/%/value".format(track, fx, param), val.asFloat)
	}

	// plugin parameter moving from quiet to loud with the level of source: a NodeProxy, a Function (graph)
	// or a Bus. func maps level (0 to 1) to value instead. Returns the Synth, free it to stop
	*follow {|source, track, fx, param, quiet=0, loud=1, attack=0.1, release=0.5, lo= -40, hi= -6, func, server|
		var cmd = ("/follow" ++ UniqueID.next).asSymbol, synth, osc, last;
		func = func ? { |level| level.linlin(0, 1, quiet, loud) };
		server = server ? Server.default;
		synth = {
			var in = case
				{ source.isKindOf(Function) } { source.value }
				{ source.isKindOf(Bus) } { InFeedback.ar(source.index, source.numChannels) }
				{ source.ar; InFeedback.ar(source.bus.index, source.numChannels) };
			var amp = LagUD.kr(Amplitude.kr(in.asArray, 0.001, 0.2).reduce(\max), attack, release);
			SendReply.kr(Impulse.kr(30), cmd, amp);
			0
		}.play(server, addAction: \addToTail);
		osc = OSCFunc({ |msg|
			var val = func.value(msg[3].ampdb.linlin(lo, hi, 0, 1));
			if(last.isNil or: { (val - last).abs > 0.001 }, { last = val; this.param(track, fx, param, val) })
		}, cmd, server.addr);
		synth.onFree { osc.free };
		^synth
	}

	*bypass {|track, fx, flag=true|
		this.send("track/%/fx/%/bypass".format(track, fx), flag.not.binaryValue)
	}

	*record { this.send("record") }

	*stop { this.send("stop") }
}
