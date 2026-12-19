package svpp;

class Calculator{
	void add(int a) {
		System.out.println(a);
		
	
	
	}
	
	
	void add(float a) {
		System.out.println(a);
	}
	
	
	
	void add(String a) {
		System.out.println(a);
	}
	
}
public class The_concept_of_compile_polimorphism {
	
	
	
	
	public static void main(String[ ]  args) {
		Calculator c =new Calculator();
		c.add(10);
		c.add(10.5f);
		c.add("loka");
		
	}
    }