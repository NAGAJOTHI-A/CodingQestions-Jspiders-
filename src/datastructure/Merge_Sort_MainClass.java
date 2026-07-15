package datastructure;

import java.util.Arrays;

public class Merge_Sort_MainClass {

	public static void main(String args[]) {
		int[] arr= {8,1,3,7,2,4,9,6,5};
		
		mergeSort(arr,0,arr.length-1);
		System.out.print(Arrays.toString(arr));
	}
	//higher,lower
	public static void mergeSort(int[] arr,int li,int hi) {
		if(li<hi) {
			int mid=(li+hi)/2;
			mergeSort(arr,li,mid);
			mergeSort(arr,mid+1,hi);
			
			merge(arr,li,mid,hi);
		}
	}
	
	public static void merge(int[] arr,int li,int mid,int hi)
	{
	  int s1=mid-li+1;
	  int s2=hi-mid;
	  int[] LA=new int[s1];
	  int[] RA=new int[s2];
	  
	  for(int i=0;i<s1;i++) {
		  LA[i]=arr[i+li];
	  }
	  for(int i=0;i<s2;i++) {
		  RA[i]=arr[mid+1+i];
	  }
	  
	  int i=0,j=0,k=li;
	  while((i<s1)&&(j<s2)) {
		  if(LA[i]<RA[j]) {
		  arr[k++]=LA[i++];
		  }
		  else{
			  arr[k++]=RA[j++];
		  }
	  }
	  
	  //storing leftout element
	  while(i<s1) {
		  arr[k++]=LA[i++];
	  }
      while(j<s2) {
		  arr[k++]=RA[j++];
	  }
		
	}

}
