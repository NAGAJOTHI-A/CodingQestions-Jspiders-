package Accenture;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class repeatEle {

	//first repeating
	public static void main(String[] args) {
		int arr[]={4,5,1,2,5,3,1};
		// TODO Auto-generated method stub
		 Set<Integer> s=new LinkedHashSet<Integer>();
		 for(int i=0;i<arr.length;i++) {
		     
            if(s.contains(arr[i])) {
        	   System.out.println(arr[i]);
        	   System.out.println(s);
        	   break;
			 }
			 s.add(arr[i]);
			
		 }
	}

}
