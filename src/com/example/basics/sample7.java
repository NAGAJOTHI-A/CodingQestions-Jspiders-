package com.example.basics;

import java.util.Vector;

public class sample7 {
	public static void main(String args[]) {
		
		//copying from one object to another
		Vector v1=new Vector();
		v1.add(10);
		v1.add(45.7);
		v1.add("hello");
		v1.add(null);
		
		
		Vector v2=new Vector(v1);
		System.out.println(v1);
		System.out.println(v1);
	}

}
