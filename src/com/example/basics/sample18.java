package com.example.basics;
import java.util.LinkedList;

public class sample18 {


	

	public class sample2 {

	 public static void main(String args[]) {
		LinkedList v1=new LinkedList();
		v1.add(10);
		v1.add(45.7);
		v1.add("hello");
		v1.add(null);
		
		
		LinkedList v2=new LinkedList();
		v2.add(10.6);
		v2.add(457);
		v2.add("hello java");
		v2.add('h');
		
		
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);
		v1.addAll(v2);
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);

	}
	}
}
