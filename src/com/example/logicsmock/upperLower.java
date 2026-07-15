package com.example.logicsmock;

//" joHN doE! "

public class upperLower
{
 public static String solution(String str)
 {
     String res,res1;
    
     res=str.trim();
     res1=res.replaceAll("[^a-zA-Z,' ']","");
     char arr[]=res1.toCharArray();
     for(int i=0;i<arr.length;i++){
         if(arr[i]<=90){
             arr[i]=(char) (arr[i]+32);
         }
     }
     
     System.out.println(arr);
     return res1;
 }
 
	public static void main(String[] args) {
	    String s=" joHN doE! ";
	    System.out.println(s);
	   
		System.out.println(solution(s));
		
	}
}
