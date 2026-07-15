package Accenture;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class collection {
	
	// remove ovels
	// compare duplicates
	// count the character

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		String str="methodoverloading";  
		String str1=str.replaceAll("[aeiou]","");
        System.out.println(str1);
        char[] arr =str1.toCharArray();
        

        System.out.println("duplicates:");
        for(int i=0;i<arr.length-1;i++) {
        	for(int j=i+1;j<arr.length;j++) {
        	if(arr[i]==arr[j]) {
        		 System.out.print(arr[i]+" ");
        	}
        	}
        }
        
        Set<Character> t=new LinkedHashSet<Character>();
        for(int i=0;i<str1.length();i++) {
        	t.add(str1.charAt(i));
        }
        System.out.println();
        System.out.println(t);
        System.out.println(t.size());
	}

}
