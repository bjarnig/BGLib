
Striations {

	classvar <>env;
	classvar <>index;

	*load {|interpreter, environment|
		SL.load(interpreter, environment, "scdst");
		Striations.env = environment;
		Striations.index = 1;

		// TEMP: move elsewhere
		interpreter.compileFile("/Users/bjarni/Works/Pieces/ICLC/scd/lib/spatial.scd").value;
	}

	*network {
		Striations.env['network'].create( Striations.env['net'], Striations.env['events'] );
	}

	*listen {
		Routine {
			{
				Striations.env['analysis'].listen(Striations.env['network']);
				10.0.wait;
				Striations.env['network'].network();
			}.defer
		}.play(AppClock);
	}

	*behaviour {|kind=\a|

		if(kind == \settle, {
			Striations.env['network'].net.redirect("x", "g");
		});

		Striations.env['network'].behaviour(kind);
	}

	*interrupt{|items|

		Routine {

		items.do {|item|
			rrand(0.2,0.8).wait;
			Striations.env['of'].action.interrupt(item);
		};

			Striations.index = Striations.index + 1; rrand(1.2,1.8).wait;

			( "Striations.index:" + Striations.index ).postln;

			if(index == 2, {
				HP.mo.noteOn(0, 1);
				Striations.network();
				Striations.env['network'].from = 20; Striations.env['network'].to = 34;
				Striations.env['network'].clearlines = false;
				Striations.env['network'].sgWaitFrom = 10.0;
				Striations.env['network'].sgWaitTo = 15.0;
				Striations.env['network'].nodeWaitFrom = 4.0;
				Striations.env['network'].nodeWaitTo = 8.0;
			});

			if(index == 3, {
				HP.mo.noteOn(0, 1);
				Striations.network();
				Striations.env['network'].from = 35; Striations.env['network'].to = 48;
				Striations.env['network'].sgWaitFrom = 10.0;
				Striations.env['network'].sgWaitTo = 15.0;
				Striations.env['network'].nodeWaitFrom = 4.0;
				Striations.env['network'].nodeWaitTo = 8.0;
			});

			if(index == 4, {
				HP.mo.noteOn(0, 1);
				Striations.env['network'].net.redirect("x", "f");
				Striations.env['network'].from = 68; Striations.env['network'].to = 98;
				Striations.env['network'].sgWaitFrom = 8.0;
				Striations.env['network'].sgWaitTo = 18.0;
				Striations.env['network'].nodeWaitFrom = 7.0;
				Striations.env['network'].nodeWaitTo = 9.0;
			});

			if(index == 5, {
				HP.mo.noteOn(0, 1);
				Striations.network();
				Striations.env['network'].net.redirect("x", "e");
				Striations.env['network'].from = 49; Striations.env['network'].to = 67;
				Striations.env['network'].sgWaitFrom = 8.0;
				Striations.env['network'].sgWaitTo = 18.0;
				Striations.env['network'].nodeWaitFrom = 7.0;
				Striations.env['network'].nodeWaitTo = 9.0;
			});

			if(index == 6, {
				HP.mo.noteOn(0, 1);
			});


		}.play;
	}

}