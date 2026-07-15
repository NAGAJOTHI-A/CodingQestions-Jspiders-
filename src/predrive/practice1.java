package predrive;

import java.util.Arrays;

public class practice1 {
	
	
	public static void main(String args[]) {
		String str="OvErLoADiNG";
		char[] arr=str.toCharArray();
		
		System.out.println(arr);
		
		for(int i=0;i< arr.length;i++) {
			if(arr[i]>=65 && arr[i]<=90) {
				
				arr[i]=(char) (arr[i]+32);
				
			}
			else {
				arr[i]=(char) (arr[i]-32);
			}
			
		}
		
		System.out.println("-----------------------------------------");
		System.out.println(arr);
	
	}
}
