package com.example.basics;
import java.util.ArrayList;

public class sample15 {

		public static double area(int r) {
			double pi=3.14;
			return pi*r*r;
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			ArrayList<Integer> l=new ArrayList<Integer>();
			l.add(5);
			l.add(2);
			l.add(3);
	        l.forEach(o-> System.out.println(area(o)));
		}

}
