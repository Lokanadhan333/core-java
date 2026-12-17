package svpp;


	
	
	

    


	class Animal{//no access modifier for the inheriting  class
		void run() {
			System.out.println("animal");
		}
		
	}
	class Dog extends Animal{
		void stop() {
			System.out.println("dog");
		}
	}

	
	class Cat extends Animal{
		void dance() {
			System.out.println("cat");
		}
	}
	public class Demo5{
		public static void main(String[] args) {
			C c = new C();
			c.run();
		
			c.dance();
			
			
			B b =new B();
			b.run();
			b.stop();
		}

	}

	
	
	
	
	
	
	
	
	

