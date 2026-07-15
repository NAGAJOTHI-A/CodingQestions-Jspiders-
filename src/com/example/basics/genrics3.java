package com.example.basics;

import java.util.ArrayList;
import java.util.List;

public class genrics3 {

	public static void sum(List<Character> l2) {
		int sum=0;
		for(int i=0;i<l2.size();i++) {
			sum+=l2.get(i);
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		ArrayList<Character> l=new ArrayList<Character>();
		l.add('A');
		l.add('B');
		l.add('C');
		l.add('D');
		l.add('E');
		
		System.out.print(l);
		
		sum(l);

	}
}
