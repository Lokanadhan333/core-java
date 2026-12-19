package svpp;


	
	
	

    


	class X {       //no access modifier for the inheriting  class
		void run() {
			System.out.println("run");
		}
		
	}
	class Y extends X{
		void stop() {
			System.out.println("stop");
		}
	}

	
	class Z extends Y {
		void dance() {
			System.out.println("dancing");
		}
	}
	public class The_concept_of_multilevel_inheritance{
		public static void main(String[] args) {
			Z b = new Z();
			b.run();
			b.stop();
			b.dance();
		}

	}

	
	
	
	
	
	
	
	
	

