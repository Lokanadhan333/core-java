package svpp;
    


class A{//no access modifier for the inheriting  class
	void run() {
		System.out.println("run");
	}
	
}
class B extends A{
	void stop() {
		System.out.println("stop");
	}
}

// class c extends A,B {not possible in java(mulitple inheritance)
public class The_concept_inheritance {
	public static void main(String[] args) {
		B b = new B();
		b.run();
		b.stop();
	}

}
