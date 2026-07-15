package com.example.patterns;

import java.util.Map;
import java.util.TreeMap;

public class Duplicates3 {

public static void main(String[] args) {
		
		int[] arr= {1,3,2,4,3,2,1,5,5,3,2};
		
		Map<Integer,Integer> m=new TreeMap<Integer, Integer>();
		
		
		
		for(int e:arr) {
			m.put(e, m.getOrDefault(e,0)+1);
		}
		
		for( Map.Entry<Integer,Integer> map1 : m.entrySet()){
			
			System.out.println(map1.getKey()+" "+map1.getValue());
		}
	}  
}
