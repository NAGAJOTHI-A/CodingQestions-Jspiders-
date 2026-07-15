package Accenture;

public class Four {

	//Rock Paper Scissor
	public static void main(String args[]) {
		String[] arr= {"rock","paper","scissor"};
		String input="scissor";
		for(int i=0;i<arr.length;i++) {
		 if(arr[i].equals(input)&& i!=arr.length-1) {
		  System.out.println(arr[i+1]); 
		 }
		 if(i==arr.length-1 && arr[i].equals(input)) {
			 System.out.println(arr[0]); 
		 }
		}
	}
}
