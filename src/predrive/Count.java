package predrive;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
 

public class Count {
	
	public static String rev(String str) {
		String res="";
		for(int i=str.length()-1;i>=0;i--) {
			res+=str.charAt(i);
		}
		return res;
	}

	
	public static String remDup(String str) {
		
		Set<Character> set=new LinkedHashSet<Character>();
		for(int i=0;i<str.length();i++) {
			set.add(str.charAt(i));
		}
		StringBuilder sb=new StringBuilder();
		
		for(char ch:set) {
			sb.append(ch);
		}
		return sb.toString();
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		
		String[] arr=str.split(" ");
		
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=rev(arr[i]);
			arr[i]=remDup(arr[i]);
			
		}

		
		System.out.println(Arrays.toString(arr));
	}

}
