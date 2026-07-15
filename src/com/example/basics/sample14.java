package com.example.basics;
import java.util.ArrayList;

public class sample14 {
	public static void area(int r) {
		double pi=3.14;
		System.out.println(pi*r*r);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> l=new ArrayList<Integer>();
		l.add(5);
		l.add(2);
		l.add(3);
        l.forEach(o-> area(o));
	}

}
