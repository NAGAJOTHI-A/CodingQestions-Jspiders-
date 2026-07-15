package com.example.basics;
import java.util.ArrayList;

public class sample16 {

			public static int area(int b,int h) {
				
				return b*h;
			}

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				ArrayList<int[]> l=new ArrayList<int[]>();
				l.add(new int[] {5,4});
				l.add(new int[] {7,1});
				l.add(new int[] {5,3});
		        l.forEach(arr-> System.out.println(area(arr[0],arr[1])));
			}

}
