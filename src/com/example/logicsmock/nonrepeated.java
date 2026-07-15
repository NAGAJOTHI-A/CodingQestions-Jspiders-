package com.example.logicsmock;

import java.util.LinkedHashMap;
import java.util.Map;

public class nonrepeated {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="hellohihowareyouel";
		
		Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		for(int i=0;i<str.length();i++) {
			map.put(str.charAt(i), map.getOrDefault(str.charAt(i),0)+1);
		}
		
        for(Map.Entry<Character, Integer> map1:map.entrySet()) {
        	
            if(map1.getValue()==1) {	
            	System.out.println("non repeated character: "+ map1.getKey()+" "+map1.getValue());
            	return;
            }
        }
	}

}
