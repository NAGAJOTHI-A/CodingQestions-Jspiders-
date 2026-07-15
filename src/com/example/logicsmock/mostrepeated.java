package com.example.logicsmock;

import java.util.LinkedHashMap;
import java.util.Map;

public class mostrepeated {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="hellohihowareyouel";
		int max=0;
		char mch=' ';
		Map<Character,Integer> map=new LinkedHashMap<Character,Integer>();
		for(int i=0;i<str.length();i++) {
			map.put(str.charAt(i), map.getOrDefault(str.charAt(i),0)+1);
		}
		
        for(Map.Entry<Character, Integer> map1:map.entrySet()) {
        	
            if(max<map1.getValue()) {	
               max=map1.getValue();
               mch=map1.getKey();
        	
            }
        }
        System.out.println("maximum occuring character: "+mch+" "+max);
	}

}
