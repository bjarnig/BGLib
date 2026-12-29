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

	*bypass {|track, fx, flag=true|
		this.send("track/%/fx/%/bypass".format(track, fx), flag.not.binaryValue)
	}

	*record { this.send("record") }

	*stop { this.send("stop") }
}
