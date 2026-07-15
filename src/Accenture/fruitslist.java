package Accenture;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class fruitslist {

	public static void search(List<String> l,String element) {
		for(int i=0;i<l.size();i++) {
			if(l.get(i).equals(element)) {
				System.out.println(element+" position is: "+i);
			}		
		}
		
	}
	
	public static void sort(List<String> l){
		String temp;
		for(int i=0;i<l.size();i++) {
			for(int j=0;j< l.size()-1-i;j++) {
				if(l.get(j).compareTo(l.get(j+1))>0 ) {
					temp=l.get(j);
					l.set(j, l.get(j+1));
					l.set((j+1), temp);
				}
			}
		}
		System.out.println(l);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> l=new ArrayList<String>(Arrays.asList("Cherry","Fig","Apricot","Butternut squash","Guava","Date","Kiwi","Elderberry","Lemon","Honeydew melon"));
		System.out.println(l);
		
		String element="Kiwi";
		search(l,element);
		
		sort(l);

	}

}
