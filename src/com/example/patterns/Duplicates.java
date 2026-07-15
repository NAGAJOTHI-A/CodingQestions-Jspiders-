package com.example.patterns;

import java.util.LinkedHashMap;
import java.util.Map;

public class Duplicates {

	public static void main(String[] args) {
		
		String str="hello hello hi java java";
		
		Map<String,Integer> m=new LinkedHashMap<String, Integer>();
		String[] arr=str.split(" ");
		
		
		for(String str1:arr) {
			m.put(str1, m.getOrDefault(str1,0)+1);
		}
		
		for( Map.Entry<String,Integer> map1 : m.entrySet()){
			
			System.out.println(map1.getKey()+" "+map1.getValue());
		}
		
	}                                                                                                
}
