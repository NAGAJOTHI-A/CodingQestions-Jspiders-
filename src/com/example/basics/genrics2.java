package com.example.basics;

import java.util.ArrayList;
import java.util.List;

public class genrics2 {

	public static void sum(List<Float> l2) {
		float sum=0;
		for(int i=0;i<l2.size();i++) {
			sum+=l2.get(i);
		}
		System.out.println(sum);
	}

	public static void main(String[] args) {
		ArrayList<Float> l=new ArrayList<Float>();
		l.add(10.5f);
		l.add(20.1f);
		l.add(30.6f);
		l.add(40.2f);
		l.add(50.6f);
		
				
		sum(l);

	}
}
