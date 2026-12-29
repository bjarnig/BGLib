# BGLib

SuperCollider utilities: pseudo-UGens and language-side utilities.

## Install

Clone into the Extensions folder and recompile the class library. Some UGens and `Dome` need sc3-plugins. `BGLib.interrupt`, `drop`, `disturb`, `hinder`, `cut` and `fspread` need [OF](https://github.com/bjarnig/OF), and `disturb` the Feedback quark.

```
cd ~/Library/Application\ Support/SuperCollider/Extensions
git clone git@github.com:bjarnig/BGLib.git
```

## Utilities

```supercollider
BGLib.boot(16, 2);                                     // set the usual options and boot

b = BGLib.loadFolderSamples("~/Works/SND/impulses/");  // Array of Buffers, a folder or a glob
d = BGLib.loadFolderDict("~/Works/SND/impulses/");     // d[\clicka]
c = BGLib.loadMono("~/Works/SND/impulses/", 0);        // one channel, from a file, folder or list
w = BGLib.loadWavetables("~/Works/SND/waves/", 4096);  // wavetable buffers for Osc / VOsc
g = BGLib.grainWindow(0.1, 0.01);                      // Env([0,1,0], [atk, rel], [8,-4]) as a Buffer
p = BGLib.patternToBuffer(Pbrown(-0.8, 0.8, 0.1), 2);  // pattern values as raw samples

// drift the parameters of a proxy at random, every 10 to 25 seconds; r.stop ends it
r = BGLib.wander(Ndef(\fbx), (feedback: [1.0001, 1.001], delay: [0.02, 0.05]), 10, 25);

m = BGLib.midiOut;                                     // IAC "BG.Virtual", created once
BGLib.ccMap(Ndef(\x), \freq, 21, 20, 2000, \exp);      // CC 21 onto a parameter
BGLib.onsetFollow({ SoundIn.ar(0) }, 0.5, { |amp| amp.postln });

BGLib.rec("take");                                     // timestamped file on the Desktop
BGLib.recordChannels("piece", 16, 60);                 // one mono file per channel
BGLib.cdp("blur blur", "~/in.wav", "~/out.wav", "50"); // CDP command, run in Terminal

BGReaper.open("~/Desktop", "sketch");                  // new REAPER project from the SC Mixer template
BGReaper.play(\nz, \fm);                               // each Ndef on its own track, then BGReaper.db(\nz, -6)
BGReaper.record; BGReaper.marker(\dense); BGReaper.stop;
BGReaper.export;                                       // stems and mix beside the project
BGReaper.db(1, -6);                                    // REAPER track 1 over OSC, port 8000; track 0 is the master
BGReaper.param(1, 1, 2, 0.6);                          // track, fx, parameter, value 0 to 1
f = BGReaper.follow(Ndef(\a), 2, 1, 1, 0.6, 0.1);       // quiet a, 0.6; loud a, 0.1; f.free ends it

Dome.load;                                             // VBAP layouts \coined, \inv, \zigzag
VBAP.ar(16, sig, Dome.at(\coined), azi, ele);
```

Most methods take an optional `server` (default `Server.default`) and an `action` called once the buffers are on the server.
