SLViews {

	var <>n;

	init {|addr="127.0.0.1",port=57121|

//		"## init streamlines ##".postln;

		Ndef.clear;
		this.n = NetAddr.new(addr, port);
	}

	browser {
		// "open -a \"Google Chrome\" --args --app=http://localhost:3000".unixCmd;
		//"open -n -a safari http://localhost:3000/?agent=x".unixCmd;
		"/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome --app=http://localhost:3000/network".unixCmd;
	}

	detach {|agent="x", snd="nanite", type="maxAge"|
		("detatch:" + agent + snd + type).postln;
		n.sendMsg("/", (\agent : agent, \action : "detach", \type : type, \id: snd).asString);
		OSCdef(("attach."++snd), {});
	}

	detachAll {
		"detatch:all".postln;
		n.sendMsg("/", (\agent : "x", \action : "detachAll").asString);
		n.sendMsg("/", (\agent : "y", \action : "detachAll").asString);
		OSCdef.freeAll;
	}

	scene {|agent, scene, factor=0.8|

		if(agent == ["x", "y"], {

			n.sendMsg("/", (\agent : "x", \action : "scene", \index : 2).asString);
			n.sendMsg("/", (\agent : "y", \action : "scene", \index : 6).asString);

		})
	}

	focus {|agent, scene|
		n.sendMsg("/", (\agent : agent, \action : "scene", \index : scene).asString);
	}

	start {|ref="x"|

		n.sendMsg("/", (\agent : ref, \action : "start").asString);

		if(ref == "y", {
			n.sendMsg("/", (\agent : "y", \action : "scene", \index : 6).asString);
		})
	}

	redirect {|ref="x", type="a"|
		n.sendMsg("/", (\agent : ref, \action : "redirect", \type: type).asString);
	}

	sharpen {|ref="x", type="a"|
		n.sendMsg("/", (\agent : ref, \action : "redirect", \type: type).asString);
	}

	focusIter {|agent, times=5, wait=1|
		{
			this.sharpen("x", "abcdefghijklmnoprst".choose);
			this.sharpen("y", "abcdefghijklmnoprst".choose);
			wait.wait;
		}.fork
	}

	seed {|ref="x"|

		n.sendMsg("/", (\agent : "x", \action : "scene", \index : 7).asString);
		n.sendMsg("/", (\agent : "y", \action : "scene", \index : 8).asString);
	}

	network {|ref="x", msg=""|

		n.sendMsg("/", (\agent : "x", \action : "network", \network : msg).asString);
	}

	setup {|ref="x", msg=""|

		n.sendMsg("/", (\agent : "x", \action : "setup", \network : msg).asString);
	}

	subgraph {|ref="x", msg="", clear=false|

		n.sendMsg("/", (\agent : "x", \action : "subgraph", \network : msg, \clear: clear).asString);
	}

	selected {|ref="x", id="", clear=false|

		n.sendMsg("/", (\agent : "x", \action : "selected", \id : id, \clear: clear).asString);
	}

	connect {|ref="x", msg=""|

		n.sendMsg("/", (\agent : "x", \action : "connect", \connect : msg).asString);
	}

	terminate {|self, ref="x"|

		n.sendMsg("/", (\agent : "x", \action : "destroy").asString);
		n.sendMsg("/", (\agent : "y", \action : "destroy").asString);
	}

}
