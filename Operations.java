package Queue_Basics;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
public class Operations {
	public static void main(String[] args) {
	     Queue <Integer> q=new ArrayBlockingQueue<>(5);
	     q.offer(10);
	     q.offer(20);
	     q.offer(30);
	     q.offer(40);
	     q.offer(50);
	     q.offer(60);
	     System.out.println(q);
	     try {
	     q.add(100);
	     }
	     catch(Exception e) {
	    	 System.out.println(e);
	     }
	     System.out.println(q);
	}
}