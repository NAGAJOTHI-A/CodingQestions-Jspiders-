package com.example.basics;
import java.util.ArrayList;

public class sample17 {




				public static double area(int a,int b,int h) {
					
					double res = (0.5)*(b+h)*h;
					return res;
				}

				public static void main(String[] args) {
					// TODO Auto-generated method stub
					ArrayList<int[]> l=new ArrayList<int[]>();
					l.add(new int[] {5,4,3});
					l.add(new int[] {7,1,2});
					l.add(new int[] {5,3,7});
			        l.forEach(arr-> System.out.println(area(arr[0],arr[1],arr[2])));
				}

	}


