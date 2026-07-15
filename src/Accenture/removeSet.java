package Accenture;

import java.util.Set;
import java.util.TreeSet;

public class removeSet {
	
	public static void main(String args[]) {
		Set<Integer> s1=new TreeSet<Integer>();
		s1.add(10);
		s1.add(20);
		s1.add(30);
		s1.add(40);
		Set<Integer> s2=new TreeSet<Integer>();
		s2.add(20);
		s2.add(40);
		s2.add(60);
		s2.add(80);
		s1.removeAll(s2);
		System.out.println(s1);
		
	}

}
