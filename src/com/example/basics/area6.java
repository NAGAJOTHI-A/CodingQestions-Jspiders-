package com.example.basics;

interface Rectangle
{
  void area();
}

public class area6 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Rectangle R= ()->{
			 int b=2;
			 int h=4;
			 int area=b*h;
			 System.out.println(area);
		 };
		 R.area();	 
	}
}
