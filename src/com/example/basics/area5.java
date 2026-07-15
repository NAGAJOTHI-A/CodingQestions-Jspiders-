package com.example.basics;

interface Rectan
{
 int area();
}

public class area5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Rectan R= ()->{
			 int b=2;
			 int h=4;
			 int area=b*h;
		     return area;
		 };
		 System.out.println(R.area());	 
	}
}