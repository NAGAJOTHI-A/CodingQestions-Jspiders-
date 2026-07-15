package com.example.basics;

import java.util.Vector;

public class sample8 {

	public static void main(String[] args) {
		
			
			//clear ,isEmpty
			Vector v1=new Vector();
			v1.add(10);
			v1.add(45.7);
			v1.add("hello");
			v1.add(null);
			
			
//			v1.clear();
			System.out.println(v1);
			
			if(v1.isEmpty()) {
				System.out.println("vector is Empty");
			}
			else {
				System.out.println("Vector is not Empty");
			}
		}


	

}
