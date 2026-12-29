Mlfo {

	classvar <>mo;

	*load {|interpreter, driver="IAC Driver", port="BG.Virtual"|
		MIDIClient.init; MIDIIn.connectAll;
		Mlfo.mo = MIDIOut.newByName(driver, port);
	}

	*stream {|ugen, freq=1, freqfrom=1,freqto=10, time=0.01, channel=1, cc=1 srcfrom=0.0, srcto=1.0, dstfrom=0.0, dstto=127.0, lagTime=0.1, debug=true|

		Routine {

			var bus = Bus.control(Server.default, 1); Server.default.sync;

			{ Out.kr(bus, Lag.kr(ugen.kr(freq:freq,freqfrom:freqfrom,freqto:freqto), lagTime)) }.play; Server.default.sync;

			inf.do {
				var value = bus.getSynchronous.linlin(srcfrom,srcto,dstfrom,dstto);
				Mlfo.mo.control(channel, cc, value);
				if(debug == true, { value.postln });
				time.wait;
			}

		}.play

	}

}
