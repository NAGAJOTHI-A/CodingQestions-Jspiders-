package Accenture;

import java.util.ArrayList;
import java.util.TreeSet;
import java.util.List;
import java.util.Set;

public class Duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          List<Integer> l1=new ArrayList<Integer>();
          l1.add(10);
          l1.add(20);
          l1.add(30);
          l1.add(40);
          l1.add(50);
          l1.add(60);
          List<Integer> l2=new ArrayList<Integer>();
          l2.add(10);
          l2.add(30);
          l2.add(50);
          l2.add(70);
          l2.add(90);
          l2.add(100);
          Set<Integer> s=new TreeSet<Integer>();
          for(int i:l1) {
        	  s.add(i);
          }
         
//          s.forEach(o1-> System.out.print(o1+" ")); //common     
          for(int i=0;i<l2.size();i++) {
        	                                      
        		boolean flag=s.contains(l2.get(i));
        		if(flag) {
        			System.out.print(l2.get(i)+" ");
        		}  
          }
	}

}
