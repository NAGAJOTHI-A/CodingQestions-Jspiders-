package datastructure;



class Stackpgm{
	int[] stack;
	int topOfStack;
	
	
	
	public Stackpgm(int size) {
		stack=new int[size];
		topOfStack=-1;
	}
	public boolean isEmpty() {
		return topOfStack==-1;
	}
	public boolean isFull() {
		return topOfStack==stack.length-1;
	}
	public void push(int value) {
		if(isFull()) {
			System.out.println("The stack is full");
		}else {
			stack[++topOfStack]=value;
			System.out.println("The value "+value+" is added into the stack");
		}
	}
	public void peek() {
		if(isEmpty()) {
			System.out.println("The stack is empty");
		}else {
			System.out.println("The value "+stack[topOfStack]+" is top of  the stack");
		}
	}
	public void pop() {
		if(isEmpty()) {
			System.out.println("The stack is empty");
		}else {
			int value=stack[topOfStack];
			topOfStack--;
			System.out.println("The value "+value +" is deleted from stack");
		}
	}
	public void delete() {
		stack=null;
		System.out.println("The stack is deleted");
	}
}



public class PrimitiveDataStack {
	public static void main(String[] args) {
		Stackpgm s=new Stackpgm(4);
		System.out.println("------------insertion-------------");
		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);
		System.out.println("-----------peek----------------");
		s.peek();
		System.out.println("-------------pop--------------");
		s.pop();
		s.peek();
		s.delete();
//		s.peek();
	}
}