package datastructure;

public class TwoDimention {

	
		int[][] arr;
		
		 TwoDimention(int rowSize,int colSize) {
			this.arr= new int[rowSize][colSize];
			for(int i=0;i<rowSize;i++) {
				for(int j=0;j< colSize;j++) {
				arr[i][j]=Integer.MIN_VALUE;
				}
			}
					
		}
		
		public void insertion(int row,int col,int value) {
			try {
				if(arr[row][col] == Integer.MIN_VALUE) {
					arr[row][col]=value;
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
				for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j] +" ");
				}
				System.out.println();
			}
		}
		
		public void searchByValue(int searchvalue) {
			try {
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
			if(searchvalue == arr[i][j]) {
				System.out.println("value is present in the index of: ("+i+","+j+")");
				return;
			}}}
			System.out.println("the value is not present");
			}
			catch(Exception e) {
				System.out.println("Inavalid value");
			}
			
		}
		public void searchByIndex(int row,int col) {
			try {
			
			if(arr[row][col] != Integer.MIN_VALUE) {
				System.out.println("value "+arr[row][col] +" is present");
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
					for(int j=0;j<arr[i].length;j++) {
					if(arr[i][j]==SearchValue) {
						arr[i][j]=Integer.MIN_VALUE;
						System.out.println("the value is deleted");
						return;
					}
					
				}}
				System.out.println("The value is not present");
			}
			catch(Exception e) {
				System.out.println("Invalid Value");
			}
		}
	public void deleteByIndex(int row,int col) {
			
			try {
				
					if(arr[row][col]!=Integer.MIN_VALUE) {
						arr[row][col]=Integer.MIN_VALUE;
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
			TwoDimention td=new TwoDimention(3,3); 
			td.insertion(0,0,10);
			td.insertion(0,1,20);
			td.insertion(0,2,30);
			td.insertion(1,0,40);
			td.insertion(1,1,50);
			td.insertion(1,2,60);
			td.insertion(2,0,70);
			td.insertion(2,1,80);
			td.insertion(2,2,90);
			
			td.traverse();
			td.searchByValue(20);
			td.searchByIndex(1,2);
			td.searchByIndex(1,3);
			
			td.deleteByValue( 20);
			td.deleteByIndex(2,2);
			td.traverse();
		}
		
		
	}


