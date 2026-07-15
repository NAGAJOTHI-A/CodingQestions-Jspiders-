package datastructure;

import java.util.Arrays;

public class insertionSort {

	public static void sorting(int[] arr) {
		int min,temp;
		
		for(int i=0;i<arr.length;i++) {
			
			min=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
			}
			temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
		
		System.out.println(Arrays.toString(arr));
		
	}

	public static void main(String[] args) {
	    
		int[] arr= {4,6,5,9,8,4,1,2,3};
		sorting(arr);

	}

}
