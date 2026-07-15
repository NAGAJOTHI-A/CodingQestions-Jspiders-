package com.example.basics;

//1/2*b*h
interface Square
{
 void area();
}

public class area1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Square S=()->{
			 int a=5;
			 int area=a*a;
			 System.out.println(area);
		 };
		 S.area();	 
	}
}
