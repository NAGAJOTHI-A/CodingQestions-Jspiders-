package com.example.basics;

public class findfact {

	static void findF(int n) {
		for(int i=1;i<=n ;i++) {
			if(n%i == 0) {
				System.out.print(i+" ");			}
		}
	}
	
	public static void main(String[] args) {
		int n=54;
		findF(n);
           
	}

}
