package com.example.basics;

import java.util.Vector;

public class sample4 {
 public static void main(String args[]) {
	 Vector v1=new Vector();
		v1.add(10);
		v1.add(20);
		v1.add(30);
		v1.add(40);
		
		
		Vector v2=new Vector();
		v2.add(30);
		v2.add(40);
		v2.add(50);
		v2.add(60);
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);
		v1.removeAll(v2);
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);
	 
 }
	
}
