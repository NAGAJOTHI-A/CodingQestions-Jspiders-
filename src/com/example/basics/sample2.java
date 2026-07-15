package com.example.basics;

import java.util.Vector;

public class sample2 {

 public static void main(String args[]) {
	Vector v1=new Vector();
	v1.add(10);
	v1.add(45.7);
	v1.add("hello");
	v1.add(null);
	
	
	Vector v2=new Vector();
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
