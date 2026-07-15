package datastructure;

public class ObjectArray {

 //details of person
	
	  private Details[] details;

      public ObjectArray(int size) {
	   super();
	   this.details = new Details[size];
      }
 
    public void insertion(int index,String name,String email,int age) {
	 
	 try {
		 if(details[index]==null) {
			 details[index]=new Details(name,email,age);
			 System.out.println("value: "+name+" is inserted");
		 }
		 else {
			 System.out.println(" the cell is already filled");
		 }
	 }
	 catch(Exception o) {
		 System.out.println("Invalid index.");
	 }
	 
 }
 
  public void traverse() {
	 System.out.println("SeatNo \t Name \t Email \t\t\t Age");
	 for(int i=0;i<details.length;i++) {
		 //null
		 if(details[i]!=null) {
			 System.out.println((i+1)+"\t"+details[i].getName()+ "\t"+ details[i].getEmail()+"\t"+details[i].getAge());
			 
		 }
	 }
  }
  
  public void searchBySeatno(int searchvalue) {
		try {
		for(int i=0;i<details.length;i++) {
		//search for
		if(searchvalue == (i+1)) {
			System.out.println((i+1)+"\t"+details[i].getName()+"\t"+ details[i].getEmail()+"\t"+details[i].getAge());
			return;
		} }
		System.out.println("the SeatNo is Empty");
		}
		catch(Exception e) {
			System.out.println("Invalid Input");
		}
		
	}
  
  public void searchByName(String searchvalue) {
	   boolean flag=false;
		try {
		for(int i=0;i<details.length;i++) {
		//search for
		
		if(searchvalue .equals ( details[i].getName())) {
			flag=true;
			System.out.println((i+1)+"\t"+details[i].getName()+"\t"+ details[i].getEmail()+"\t"+details[i].getAge());
			return;
		} }
		if(!flag) {
			System.out.println("Name is not matching");
		}
		}
		catch(Exception e) {
			System.out.println("Invalid Input");
		}
		
	}
	  
	public static void main(String args[]) {
		ObjectArray obj=new ObjectArray(5);
		obj.insertion(0,"Alex","alex1310@gmail.com",27);   
		System.out.println("---------------------------------------------------------------------------");
		obj.traverse();
		System.out.println("---------------------------------------------------------------------------");
//		obj.searchBySeatno(2);
		obj.searchByName("Alen");
	}  
	 
	
	

}
