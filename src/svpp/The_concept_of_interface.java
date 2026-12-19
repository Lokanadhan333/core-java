package svpp;

interface Interface_class1{
	void sound();
	void eat();
}
class Interface_class2 implements Interface_class1{
	public void sound() {
		System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biriyani");
	}
}
public class The_concept_of_interface {
	
	public static void main(String[] args){
		Interface_class2 d =new Interface_class2();
		d.sound();
		d.eat();
	}
	
	
	
	
	
	
	
	
	
	
}
