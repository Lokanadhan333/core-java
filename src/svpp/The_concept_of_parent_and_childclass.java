package svpp;




class P {
	int num=100;
	void display() {
		System.out.println("parent class");
	}
}
class Chi extends P{
	int num=200;
	void show () {
		System.out.println(super.num);
		super.display();
	}
}
 public class The_concept_of_parent_and_childclass {
	 
	public static void main(String[] args) {
		Chi b= new Chi ();
		b.show();
	}

}
