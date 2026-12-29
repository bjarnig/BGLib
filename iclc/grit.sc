// Grit {
//
// 	* tilt {|type=0,duration|
//
// 		if(type == 0, {
//
// 			var winenv = Env([0, 1, 0], [0.05, 0.01], [8, -4]);
// 			var winenvbuf = Buffer.sendCollection(s, winenv.discretize, 1);
//
// 			NF(\txtn, {
// 				var buf = ~icl.ghm4.bufnum, trig, index, first, last, envbuf=~winenvbuf.bufnum;
// 				trig = Impulse.ar( EnvGen.ar( Env([10,40,10],[5,10], [2-8]).circle ) );
// 				GrainBuf.ar(8, trig, 0.3, buf, 0.1, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.2,0.7), inf)), envbuf, 512, 10)
// 			}).play;
// 		});
//
// 		if(type == 1, {
//
// 			~winenv2 = Env([0, 1, 0], [0.05, 0.2], [8, -4]); ~winenvbuf2 = Buffer.sendCollection(s, ~winenv2.discretize, 1);
//
// 			NF(\txtn2, {
// 				var buf = ~icl.ghm7.bufnum, trig, index, first, last, envbuf=~winenvbuf2.bufnum;
// 				trig = Impulse.ar( EnvGen.ar( Env([20,2,18],[5,10], [2-8]).circle ) );
// 				GrainBuf.ar(8, trig, 0.3, buf, 0.9, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(8,-1.0,0.0), inf)), envbuf, 512, 2)
// 			}).play;
// 		});
//
// 		if(type == 2, {
//
// 			~winenv3 = Env([0, 1, 0], [0.05, 1.1], [8, -4]); ~winenvbuf3 = Buffer.sendCollection(s, ~winenv3.discretize, 1);
//
// 			NF(\txtn3, {
// 				var buf = ~icl.gibxyx.bufnum, trig, index, first, last, envbuf=~winenvbuf3.bufnum;
// 				trig = Impulse.ar( EnvGen.ar( Env([12,13,14],[5,10], [2-8]).circle ) );
// 				GrainBuf.ar(8, trig, 0.3, buf, 0.9, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(16,0.0,1.0), inf)), envbuf, 512, 3)
// 			}).play;
// 		});
//
// 		if(type == 3, {
//
// 			~winenv4 = Env([0, 1, 0], [0.001, 0.02], [8, -4]); ~winenvbuf4 = Buffer.sendCollection(s, ~winenv4.discretize, 1);
//
// 			NF(\txtn4, {
// 				var buf = ~icl.lllf.bufnum, trig, index, first, last, envbuf=~winenvbuf4.bufnum;
// 				trig = Impulse.ar( EnvGen.ar( Env([2,12,4],[5,10], [2-8]).circle ) );
// 				BPF.ar(GrainBuf.ar(8, trig, 0.3, buf, 1.1, 0, 2, Demand.ar(trig, 0, Dseq(Array.rand(60,-1.0,1.0), inf)), envbuf, 512, 2), 800, 0.001, 20)
// 			}).play;
// 		});
// 	}
// }