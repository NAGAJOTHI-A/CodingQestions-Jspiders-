package com.example.basics;

interface Rect
{
 void area(int b,int h);
}

public class area4 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Rect R= (int b,int h)->{
			 
			 int area=b*h;
			 System.out.println(area);
		 };
		 R.area(2,4);	 
	}
}