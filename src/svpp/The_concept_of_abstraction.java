package svpp;

abstract class Abstraction_class1{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Abstraction_class2 extends Abstraction_class1{
	@Override
	void sound() {
		System.out.println("dog");
	}
}
class Abstraction_class3 extends Abstraction_class1{
	@Override
	void sound() {
		System.out.println("cat");
	}
}

public class The_concept_of_abstraction {
public static void main(String[] args) {
	Abstraction_class2  a =new Abstraction_class2();
	a.sound();
	a.eat();
	Abstraction_class3 b =new Abstraction_class3();
	b.sound();
	b.eat();
	
	
}
}
