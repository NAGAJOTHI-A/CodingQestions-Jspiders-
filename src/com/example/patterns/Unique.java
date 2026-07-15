package com.example.patterns;

import java.util.LinkedHashMap;
import java.util.Map;

public class Unique {
	public static void main(String[] args) {
		
		String str="hihihihello";
		
		Map<Character,Integer> m=new LinkedHashMap<Character, Integer>();
		char[] arr=str.toCharArray();
		
		
		for(char c:arr) {
			m.put(c, m.getOrDefault(c,0)+1);
		}
		
		for( Map.Entry<Character,Integer> map1 : m.entrySet()){
		  if(map1.getValue()==1) {	
			System.out.println(map1.getKey()+" "+map1.getValue());
		} }
	  

}
}
