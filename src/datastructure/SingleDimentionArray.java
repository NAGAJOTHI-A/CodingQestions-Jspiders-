package datastructure;

public class SingleDimentionArray {
	int[] arr;
	
	public SingleDimentionArray(int size) {
		this.arr= new int[size];
		for(int i=0;i< arr.length;i++) {
			arr[i]=Integer.MIN_VALUE;
		}
				
	}
	
	public void insertion(int index,int value) {
		try {
			if(arr[index] == Integer.MIN_VALUE) {
				arr[index]=value;
				System.out.println("Value: "+value+" is inserted");
			}
			else {
				System.out.println("The cell is already filled");
			}
		} catch(Exception e) {
			 System.out.println("Invalid Index");
		}
	}
	
	public void traverse() {
		for(int i=0;i<arr.length;i++) {
			System.out.println(i+" "+arr[i]);
		}
	}
	
	public void searchByValue(int searchvalue) {
		try {
		for(int i=0;i<arr.length;i++) {
		if(searchvalue == arr[i]) {
			System.out.println("value is present in the index of: "+i);
			return;
		}}
		System.out.println("the value is not present");
		}
		catch(Exception e) {
			System.out.println("Inavalid value");
		}
		
	}
	public void searchByIndex(int index) {
		try {
		
		if(arr[index] != Integer.MIN_VALUE) {
			System.out.println("value "+arr[index] +"is present");
			return;
		}else {
		System.out.println("the cell is empty");}
		}
		catch(Exception e) {
			System.out.println("Inavalid index");
		}
		
	}
	
	
	public void deleteByValue(int SearchValue) {
		
		try {
			for(int i=0;i<arr.length;i++) {
				if(arr[i]==SearchValue) {
					arr[i]=Integer.MIN_VALUE;
					System.out.println("the value is deleted");
					return;
				}
				
			}
			System.out.println("The value is not present");
		}
		catch(Exception e) {
			System.out.println("Invalid Value");
		}
	}
public void deleteByIndex(int index) {
		
		try {
			
				if(arr[index]!=Integer.MIN_VALUE) {
					arr[index]=Integer.MIN_VALUE;
					System.out.println("the value is deleted");
					
				}
				
				else {
			System.out.println("The cell is empty");}
		}
		catch(Exception e) {
			System.out.println("Invalid index");
		}
	}
	
	
	

	public static void main(String[] args) {
		SingleDimentionArray sd=new SingleDimentionArray(5); 
		sd.insertion(0,10);
		sd.insertion(2,20);
		sd.insertion(2,30);
		sd.insertion(3,40);
		sd.insertion(4, 0);
		
		sd.traverse();
		sd.searchByValue(20);
		sd.searchByIndex(1);
		sd.searchByIndex(5);
		
		sd.deleteByValue( 20);
		sd.deleteByIndex(4);
		sd.traverse();
	}

}
