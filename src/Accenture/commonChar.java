package Accenture;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class commonChar {

	public static void main(String[] args) {
	
		String s1="apple";
		String s2="grape";
		Set<Character> s=new LinkedHashSet<Character>();
		for(int i=0;i<s1.length();i++) {
			s.add(s1.charAt(i));
		}
	     boolean flag;
		for(int i=0;i<s2.length();i++) {
			flag =s.contains(s2.charAt(i));
			if(flag) {
				System.out.print(s2.charAt(i)+" ");
			}
		}

	}

}
