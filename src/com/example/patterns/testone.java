package com.example.patterns;

public class testone {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="I&Know$java@program#";
		
		String str1=str.replaceAll("[^a-z A-Z]", "");
		String str2=str1.toLowerCase();
		
		char[] arr=str.toCharArray();
		int j=str2.length()-1;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)>65) {
				
				arr[i]=str2.charAt(j);
				j--;
			}
			
		}
		System.out.println(arr);
		

	}

}
