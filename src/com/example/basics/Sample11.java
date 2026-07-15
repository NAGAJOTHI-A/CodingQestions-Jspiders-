package com.example.basics;
import java.util.PriorityQueue;

public class Sample11 {


	 public static void main(String args[]) {
		//add
		PriorityQueue p=new PriorityQueue();
		p.add(10);
		p.add(45);
		p.add(20);
		p.add(5);
		System.out.println(p);
		
		System.out.println(p.peek());
		System.out.println(p);
		
	      int size=p.size();
		for(int i=0;i<size;i++) {
			System.out.println(p.poll());
		} 
		System.out.println(p);
	}

}
