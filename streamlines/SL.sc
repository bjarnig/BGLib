SL {

	*loadBuffers {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/buffers.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSynths {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/synths.scd"|
		interpreter.compileFile(path).value;
	}

	*loadSpatial {|interpreter, path="/Users/bjarni/Works/Pieces/ICLC/scd/lib/spatial.scd"|
		interpreter.compileFile(path).value;
	}

	*load {|interpreter, environment, scd="scd"|

		interpreter.postln;

		Server.default.waitForBoot {

			"## SL loading...".postln;

			HP.load(interpreter);

			if(environment[\of].notNil,{ ~of = nil });
			environment[\of] = OF(interpreter);

			if(environment[\net].notNil,{ ~net = nil });
			environment[\net] = SLViews(interpreter);

			Server.default.sync; 0.2.wait;
			environment[\net].init();

			// MIDIClient.init;
			Server.default.sync; 0.2.wait;

			environment[\mo] = MIDIOut.newByName("IAC Driver", "BG.Virtual");

			environment[\analysis] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/"++scd++"/src/Analysis.scd").value;
			environment[\network] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/"++scd++"/src/Network.scd").value;
			environment[\events] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/"++scd++"/src/Events.scd").value;
			environment[\ml] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/"++scd++"/src/ML.scd").value;

			("## SL loading complete for " ++ scd).postln;
		}
	}

	*refresh {|interpreter, environment|

		"## SL refresh...".postln;

		environment[\analysis] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/scd/src/Analysis.scd").value;
		environment[\network] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/scd/src/Network.scd").value;
		environment[\events] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/scd/src/Events.scd").value;
		environment[\ml] = interpreter.compileFile("/Users/bjarni/Works/ML/projects/Streamlines/scd/src/ML.scd").value;

	}
}
