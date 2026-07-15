package datastructure;

import java.util.Stack;

public class WebHistory {

	private Stack<String> backward_Stack,forward_Stack;
	private String currentPage;
	
	public WebHistory() {
		backward_Stack=new Stack<String>();
		forward_Stack=new Stack<String>();
		this.currentPage="Homepage";
	}
	public void visit_Page(String page) {
	   backward_Stack.push(currentPage);
       currentPage=page;
       forward_Stack.clear();
	}
	
	public void previous_Page() {
		if(!backward_Stack.isEmpty()) {
			  forward_Stack.push(currentPage);
			  currentPage=backward_Stack.pop();
		}
		
	}
	
	public void next_Page() {
		if(!forward_Stack.isEmpty()) {
			  backward_Stack.push(currentPage);
			  currentPage=forward_Stack.pop();
		}
		
	}
	
	public String getCurrentPage() {
		return currentPage;
	}
	
	public void displayHistory(){
		while(!backward_Stack.isEmpty()) {
			System.out.println(backward_Stack.pop());
		}
		
	}
	
	public void delete() {
		forward_Stack=null;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebHistory w=new WebHistory();
		System.out.println("--------------------------------------");
		System.out.println(w.getCurrentPage());
		w.visit_Page("facebook");
		w.visit_Page("mobile");
		;
		System.out.println(w.getCurrentPage());
		System.out.println("--------------------------------------");
		w.visit_Page("apple");
		System.out.println(w.getCurrentPage());
		System.out.println("--------------------------------------");
		w.displayHistory();
		System.out.println("--------------------------------------");
		w.previous_Page();
		System.out.println(w.getCurrentPage());
		w.previous_Page();
		
		System.out.println(w.getCurrentPage());
		System.out.println("--------------------------------------");
		w.next_Page();
		System.out.println(w.getCurrentPage());
		System.out.println("--------------------------------------");
	}

}
