// REAPER as a mixer over OSC; fx and params count from 1. A track is a number, 0 being the master,
// or the name of an Ndef given to play
BGReaper {

	classvar <>addr, <tracks, <session;

	*initClass {
		addr = NetAddr("127.0.0.1", 8000);
		tracks = IdentityDictionary.new;
	}

	*support { ^"~/Library/Application Support/REAPER/".standardizePath }

	// a new dated folder in dir with a project from the SC Mixer template, opened in REAPER; returns its path
	*open {|dir="~/Desktop/", name="sc"|
		var folder = dir.standardizePath +/+ name ++ "_" ++ Date.getDate.stamp;
		File.mkdir(folder);
		session = folder +/+ name ++ ".RPP";
		File.copy(this.support +/+ "ProjectTemplates/SC Mixer.RPP", session);
		tracks.clear;
		("open -a REAPER " ++ session.shellQuote).unixCmd(postOutput: false);
		^session
	}

	// plays each Ndef into the next free stereo track and names the track after it
	*play {|...keys|
		keys.do { |key|
			var n;
			if(key.isKindOf(Symbol).not, { key = key.key });
			n = tracks[key] ?? { (1..8).detect { |i| tracks.includes(i).not } };
			if(n.isNil, { "BGReaper: no free track for %".format(key).warn }, {
				tracks[key] = n;
				this.send("track/%/name".format(n), key.asString);
				Ndef(key).play((n - 1) * 2, 2);
			})
		}
	}

	*num {|track|
		if(track.isKindOf(Symbol).not, { ^track });
		^tracks[track] ?? { Error("BGReaper: no track for %".format(track)).throw }
	}

	*send {|path ...args| addr.sendMsg("/" ++ path, *args) }

	// fader position 0 to 1, where 0.716 is 0 dB
	*vol {|track, val| this.send("track/%/volume".format(this.num(track)), val.asFloat) }

	*db {|track, db| this.send("track/%/volume/db".format(this.num(track)), db.asFloat) }

	// -1 to 1
	*pan {|track, pos| this.send("track/%/pan".format(this.num(track)), pos.linlin(-1, 1, 0.0, 1.0)) }

	*mute {|track, flag=true| this.send("track/%/mute".format(this.num(track)), flag.binaryValue) }

	*solo {|track, flag=true| this.send("track/%/solo".format(this.num(track)), flag.binaryValue) }

	// plugin parameter, 0 to 1
	*param {|track, fx, param, val|
		this.send("track/%/fx/%/fxparam/%/value".format(this.num(track), fx, param), val.asFloat)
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
		this.send("track/%/fx/%/bypass".format(this.num(track), fx), flag.not.binaryValue)
	}

	// starts after everything already recorded
	*record {
		this.send("action/40043");
		this.send("record")
	}

	// named marker at the current position
	*marker {|name="mark"|
		this.send("action/40157");
		SystemClock.sched(0.2, { this.send("lastmarker/name", name.asString); nil });
	}

	// keeps the recorded takes without asking, and saves a project made with open
	*stop {
		this.send("action/40667");
		if(session.notNil, { this.send("action/40026") });
	}

	// stems and mix of the open project, see SC Export.lua
	*export {
		("/Applications/REAPER.app/Contents/MacOS/REAPER -nonewinst -noactivate "
			++ (this.support +/+ "Scripts/SC Export.lua").shellQuote).unixCmd(postOutput: false)
	}
}
