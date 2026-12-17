package svpp;




class A {
	int num=100;
	void display() {
		System.out.println("parent class");
	}
}
class B extends A{
	int num=200;
	void show () {
		System.out.println(super.num);
		super.display();
	}
}
 public class The_concept_of_parent_and_childclass {
	 
	public static void main(String[] args) {
		B b= new B();
		b.show();
	}

}
