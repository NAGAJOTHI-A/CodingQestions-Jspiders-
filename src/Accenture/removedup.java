package Accenture;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class removedup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Character> l1= new ArrayList<Character>(Arrays.asList('A','C','A','B','B','D','E','F','F','G'));
		Set<Character> s=new TreeSet<Character>(l1);
        System.out.print(s);
	}

}
