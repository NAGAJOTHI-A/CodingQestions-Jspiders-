package com.example.basics;

interface Squ
{
	int area();
	
}

public class area3 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Squ s=()->{
			
			 int a=4;
			 int area =(a*a);
			 return area;
		 };
		 System.out.println(s.area());
	}
}