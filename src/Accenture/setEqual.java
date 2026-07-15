package Accenture;

import java.util.Set;
import java.util.TreeSet;

public class setEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer> s1=new TreeSet<Integer>();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(40);
		Set<Integer> s2=new TreeSet<Integer>();
		s2.add(10);
		s2.add(20);
		s2.add(30);
		s2.add(50);
		s1.removeAll(s2);
		if(s1.isEmpty()) {
			System.out.println("Two sets are equal");
		}
		else {
			System.out.println("Two sets are not equal");
		}
		
	}

}
