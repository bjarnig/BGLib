
Streamlines {

	classvar <>env;
	classvar <>index;

	*load {|interpreter, environment|
		SL.load(interpreter, environment);
		Streamlines.env = environment;
		Streamlines.index = 1;
	}

	*network {
		Streamlines.env['network'].create( Streamlines.env['net'], Streamlines.env['events'] );
	}

	*listen {
		Routine {
			{
			Streamlines.env['analysis'].listen();
			2.1.wait;
			//Streamlines.env['network'].network(); // removed while we focus on the analysis
			}.defer
		}.play(AppClock);
	}

	*behaviour {|kind=\a|

		if(kind == \settle, {
			Streamlines.env['network'].net.redirect("x", "g");
		});

		Streamlines.env['network'].behaviour(kind);
	}

	*interrupt{|items|

		Routine {

		items.do {|item|
			rrand(0.2,0.8).wait;
			Streamlines.env['of'].action.interrupt(item);
		};

			Streamlines.index = Streamlines.index + 1; rrand(1.2,1.8).wait;

			if(index == 2, {
				Streamlines.network();
				Streamlines.env['network'].from = 25; Streamlines.env['network'].to = 50;
				Streamlines.env['network'].clearlines = false;
				//Streamlines.env['network'].network(25,50,false);
			});

			if(index == 3, {
				Streamlines.env['network'].net.redirect("x", "f");
				Streamlines.env['network'].from = 50; Streamlines.env['network'].to = 75;
				//Streamlines.env['network'].network(50,75,false);
			});

			if(index == 4, {
				Streamlines.env['network'].net.redirect("x", "e");
				Streamlines.env['network'].from = 75; Streamlines.env['network'].to = 100;
				//Streamlines.env['network'].network(75,100,false);
			});

			if(index == 5, {
				HP.mo.noteOn(0, 1);
				//Streamlines.env['network'].network(75,100,false);
			});


		}.play;
	}

}