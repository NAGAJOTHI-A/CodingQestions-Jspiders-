package com.example.basics;

interface Squar
{
	void area(int a);
	
}

public class area2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Squar s=(int a)->{
			
			 int area=(a*a);
			 System.out.println(area);
		 };
		 s.area(4);
	}
}