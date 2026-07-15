package Accenture;

import java.util.LinkedHashMap;
import java.util.Map;

public class duplicate2 {
public static void main(String[] args) {
		
		String str="hihihihello";
		
		Map<Character,Integer> m=new LinkedHashMap<Character, Integer>();
		char[] arr=str.toCharArray();
		
		
		for(char c:arr) {
			m.put(c, m.getOrDefault(c,0)+1);
		}
		
		for( Map.Entry<Character,Integer> map1 : m.entrySet()){
			
			System.out.println(map1.getKey()+" "+map1.getValue());
		}
	}     
}
