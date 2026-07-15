package com.example.basics;
import java.util.HashSet;

public class sample13 {

	


		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			 HashSet v1=new HashSet();
			v1.add(10);
			v1.add(20);
			v1.add(30);
			v1.add(40);
			
			
			HashSet v2=new  HashSet();
			v2.add(30);
			v2.add(40);
			v2.add(50);
			v2.add(60);
			System.out.println("v1 ->"+v1);
			System.out.println("v2 ->"+v2);
			v1.retainAll(v2);
			System.out.println("v1 ->"+v1);
			System.out.println("v2 ->"+v2);

		}

	

}
