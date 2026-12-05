package Queue_Basics;
class QueueInf{
	int arr[]=new int[5];
	int front;
	int rear;
	int size;
	public void enqueue(int data) {
		if(arr.length==rear) {
			System.out.println("Queue is full");
			return;
		}
		arr[rear]=data;
		rear++;
		size++;
	}
	public void display() {
	  for(int i=front;i<rear;i++) {
		  System.out.print(arr[i]+" ");
	  }
	}
	public void dequeue() {
		if(size==0) {
			System.out.println("Queue is Empty");
			return ;
		}
		System.out.println();
		int data=arr[front];
		front++;
		size--;
		System.out.println(data+"Deleated Element");
	}
}
public class Operations2_basic {
	public static void main(String[] args) {
		QueueInf q1=new QueueInf();
		q1.enqueue(10);
		q1.enqueue(20);
		q1.enqueue(30);
		q1.enqueue(40);
		q1.enqueue(50);
		q1.display();
		q1.dequeue();
		q1.display();
	}
}