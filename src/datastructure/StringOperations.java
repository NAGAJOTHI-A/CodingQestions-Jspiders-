package datastructure;

public class StringOperations {
  String[]  arr;
	
	public StringOperations(int size) {
		this.arr= new String[size];
		for(int i=0;i< arr.length;i++) {
			arr[i]=null;
		}
				
	}
	
	public void insertion(int index,String value) {
		try {
			if( arr[index]== null ){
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
	
	public void searchByValue(String searchvalue) {
		try {
		for(int i=0;i<arr.length;i++) {
		if(searchvalue .equals( arr[i])) {
			System.out.println("value "+ searchvalue+ " is present in the index of: "+i);
			return;
		}
		}
		System.out.println("the value is not present");
		}
		catch(Exception e) {
			System.out.println("Inavalid value");
		}
		
	}
	public void searchByIndex(int index) {
		try {
		
		if(!arr[index].equals(null)) {
			System.out.println("value present in the index "+index+"is: "+arr[index] +" is present");
			return;
		}else {
		System.out.println("the cell is empty");}
		}
		catch(Exception e) {
			System.out.println("Inavalid index");
		}
		
	}
	
	
	public void deleteByValue(String SearchValue) {
		
		try {
			for(int i=0;i<arr.length;i++) {
				if(arr[i].equals(SearchValue)) {
					arr[i]=null;
					System.out.println("the value "+SearchValue+" is deleted");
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
			
				if(arr[index]!=null) {
					System.out.println("the value present in the index "+index+": "+arr[index]+" is deleted");
					arr[index]=null;
					
					
				}
				
				else {
			      System.out.println("The cell is empty");}
		}
		catch(Exception e) {
			System.out.println("Invalid index");
		}
	}
	
	
	

	public static void main(String[] args) {
		StringOperations so=new StringOperations(5); 
		so.insertion(0,"hello");
		so.insertion(1,"java");
		so.insertion(2,"hi");
		so.insertion(3,"nagajothi");

		
		so.traverse();
		so.searchByValue("jothi");
		so.searchByValue("nagajothi");
		so.searchByIndex(1);
		so.searchByIndex(3);
		so.searchByIndex(4);
//		
		so.deleteByValue( "hi");
		so.deleteByValue( "jothi");
		so.deleteByIndex(1);
		so.deleteByIndex(1);
		so.traverse();
	}
}
