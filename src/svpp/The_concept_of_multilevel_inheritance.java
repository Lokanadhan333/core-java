package svpp;


	
	
	

    


	class A{       //no access modifier for the inheriting  class
		void run() {
			System.out.println("run");
		}
		
	}
	class B extends A{
		void stop() {
			System.out.println("stop");
		}
	}

	
	class C extends B{
		void dance() {
			System.out.println("dancing");
		}
	}
	public class The_concept_of_multilevel_inheritance{
		public static void main(String[] args) {
			C b = new C();
			b.run();
			b.stop();
			b.dance();
		}

	}

	
	
	
	
	
	
	
	
	

