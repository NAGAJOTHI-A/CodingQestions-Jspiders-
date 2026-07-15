package com.example.patterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class School{
	 int strength;
	 char grade;
	 double fees;
	 School(int strength,char grade,double fees){
		 this.strength=strength;
		 this.grade=grade;
		 this.fees=fees;
	}
	 @Override
	 public String toString() {
		return "School [strength=" + strength + ", grade=" + grade + ", fees=" + fees + "]";
	 }
	
}
 
 class sortStrength implements Comparator<School>{ 
	 public int compare(School o1, School o2) {
		 return (o1.grade-o2.grade);
	 }	 
 }

public class comparator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<School> l1=new ArrayList<School>();
		l1.add(new School(123,'A',45676));
		l1.add(new School(234,'B',3676));
		l1.add(new School(367,'G',15676));
		l1.add(new School(160,'F',10676));
		l1.add(new School(320,'D',35676));
		Collections.sort(l1,new sortStrength());
		for(int i=0;i<l1.size();i++) {
			School o1=(School)l1.get(i);
			System.out.println(o1);
		}
		
		
	}

	
	
}
