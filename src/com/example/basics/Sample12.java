package com.example.basics;

import java.util.PriorityQueue;

public class Sample12 {

	public static void main(String args[]) {
		PriorityQueue v1=new PriorityQueue();
		v1.add(10);
		v1.add(45);
		v1.add(32);
		v1.add(12);
		
		
		PriorityQueue v2=new PriorityQueue();
		v2.add(15);
		v2.add(14);
		v2.add(79);
		v2.add(60);
		
		
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);
		v1.addAll(v2);
		System.out.println("v1 ->"+v1);
		System.out.println("v2 ->"+v2);


}
}