package com.example.basics;
import java.util.ArrayList;
import java.util.List;

public class genrics1 {
	
	public static void sum(List<Integer> l2) {
		int sum=0;
		for(int i=0;i<l2.size();i++) {
			sum+=l2.get(i);
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		ArrayList<Integer> l=new ArrayList<Integer>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(50);
		
		System.out.print(l);		
		sum(l);

	}

}
