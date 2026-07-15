package predrive;

import java.util.Arrays;
import java.util.Scanner;

public class driveTest1 {
	
	//repeat
	static int repeating(int[] arr,int n) {
		int res=0;
		
		Arrays.sort(arr);
		int j=0;
		int[] arr1=new int[n-1];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=arr[i+1]) {
				
				arr1[j++]=arr[i];
			}
           if(arr[i]==arr[i+1]) {
				
				res=arr[i];
			}
		}
		System.out.println(Arrays.toString(arr1));
		System.out.println("missing:"+missing( arr1,n));
		return res;
	}
	
	static int missing(int[] arr,int n) {
		int res=0,sum=0;
		int total=(n*(n+1))/2;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		res=total-sum;
		return res;
	}

	public static void main(String args[]) {
		
		Scanner sc=new Scanner(System.in);
		int no=sc.nextInt();
		int[] arr=new int[no];
		for(int i=0;i<no;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("repeating:"+repeating(arr,no));
	;
		
	}

}
