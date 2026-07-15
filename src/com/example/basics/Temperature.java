package com.example.basics;

class Temp1{
	private  double min;
	private double max;
	public Temp1(double min, double max) {
		// TODO Auto-generated constructor stub
		this.min=min;
		this.max=max;
	}
	public double getMin() {
		return min;
	}
	public void setMin(double min) {
		this.min = min;
	}
	public double getMax() {
		return max;
	}
	public void setMax(double max) {
		this.max = max;
	}
	@Override
	public String toString() {
		return "Temp1 [min=" + min + ", max=" + max + "]";
	}
	
	
	
}

class Weather{
	private Temp1 temp[];
	
	public Weather(int days) {
		temp=new Temp1[days];
		
	}
	
	public void Add_Temp(int day,Temp1 t) {
		try {
		temp[day]=t;
		System.out.println("Data added..");
		}
		catch(Exception e) {
			System.out.println("Invalid day and data");
		}
	 }
	
	void all_Temp(){
		for(int i=0;i<temp.length;i++) {
			if(temp[i]!=null) {
				System.out.println(temp[i].getMax()+ " "+temp[i].getMin());
			}
		}
	}
	
	void find_Min() {
		Double min=Double.MAX_VALUE;
		int place=0;
		
		for(int i=0;i< temp.length;i++) {
		if(temp[i].getMin()<min) {
			min=temp[i].getMin();
			place=i;
		}
		}
		System.out.println("min: "+min+" place: "+place);
	}
	
	void find_Max(){
		Double max=Double.MIN_VALUE;
		int place=0;
				for(int i=0;i<temp.length;i++) {
					if(temp[i].getMax()>max ) {
						max=temp[i].getMax();
						place=i;
					}
				}
				System.out.println("max: "+max+" place: "+place);
	}
	
	void min_Avg() {
		int sum=0;
		
		
		for(int i=0;i< temp.length;i++) {
		
			sum+=temp[i].getMin();
		}
		
		System.out.println("minAvg: "+sum/temp.length);
	}
	
	void max_Avg() {
		int sum=0;
		
		
		for(int i=0;i< temp.length;i++) {
		
			sum+=temp[i].getMax();
		}
		
		System.out.println("maxAvg: "+sum/temp.length);
	}
	
	
}


public class Temperature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Weather w=new Weather(7);
		w.Add_Temp(0, new Temp1(21.1,30.6));
		w.Add_Temp(1, new Temp1(20.1,38.6));
		w.Add_Temp(2, new Temp1(19.1,37.6));
		w.Add_Temp(3, new Temp1(15.1,35.6));
		w.Add_Temp(4, new Temp1(24.1,32.6));
		w.Add_Temp(5, new Temp1(17.1,31.6));
		w.Add_Temp(6, new Temp1(16.1,39.6));
		
		w.all_Temp();
		w.find_Min();
		w.find_Max();
		w.min_Avg();
		w.max_Avg();
	}

}
