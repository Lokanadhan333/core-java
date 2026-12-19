package svpp;

import java.util.*;

public class The_concept_of_set_interface {
	public static void main(String[] args) {
		
		
		
		Set<String> n= new HashSet<>();
		n.add("dog");
		n.add("c");
		n.add("pig");
		
		System.out.println(n);
		System.out.println(n.contains("dog"));
		n.remove("dog");
		System.out.println(n);
		System.out.println(n.isEmpty());
		n.clear();
		System.out.println(n);



		
		
		
	}
	

}