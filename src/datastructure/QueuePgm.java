package datastructure;

public class QueuePgm {
	
	int[] queue;
	int toq,boq;

	public QueuePgm(int size) {
		
		queue=new int[size];
		toq=boq=-1;
		
	}
	 public boolean isFull() {
			 return toq==queue.length-1;
	}

	public boolean isEmpty() {
		return boq==-1||(boq== queue.length);
	}
   
	public void enQueue(int value) {
		if(isFull()) {
			System.out.println("Queue is full");;
		}
		else if(boq==-1) {
			boq=0;
			queue[++toq]=value;
			System.out.println("value"+value+" inserted");
		}
		else {
			queue[++toq]=value;
			System.out.println("value"+value+"inserted");
		}
	}
	
	public void deQueue(){
		if(isEmpty()) {
			System.out.println("Queue is empty");
		}
		else {
			int value=queue[boq];
			boq++;
			if(boq > toq) {
				toq=boq=-1;
			}
			System.out.println("The fetching value is:"+value);
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
		}
		else{
			System.out.println("the peek value is"+queue[boq]);
		}
		
	}
	public void delete() {
		queue=null;
		System.out.println("Queue is deleted");
	}
	
	public static void main(String[] args) {
		QueuePgm q=new QueuePgm(4);
		System.out.println("-----------  enqueue  ------------");
		q.enQueue(10);
		q.enQueue(20);
		q.enQueue(30);
		q.enQueue(40);
		q.enQueue(50);
		System.out.println("----------  peek ------------");
		q.peek();
		System.out.println("-----------  dequeue  ------------");
		q.deQueue();
		q.deQueue();
		System.out.println("----------  peek ------------");
		q.peek();
		
		System.out.println("-----------  dequeue  ------------");
		q.deQueue();
		q.deQueue();
		q.deQueue();
		q.deQueue();
		q.enQueue(60);
		
		System.out.println("----------  peek ------------");
		q.peek();
		
	}

}
