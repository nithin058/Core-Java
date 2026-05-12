package Collectionframework;

import java.util.LinkedList;
import java.util.Queue;
public class QueueDemo {
	public static void main(String[] args) {
		Queue<Integer> q=new LinkedList<>();
		//here we cant use queue becoz the queue is a interface and we cant create obj for interface
		//but we can create reference for queue
		//so in obj we wrote linkedlist bcoz we should create the obj of class that implements Queue.
		 //offer()--add elements in queue
		q.offer(2);
		q.offer(3);
		q.offer(4);
		
		System.out.println("before removal:" + q);
		//maintains INSERTION ORDER AS IT IS IMPLEMENTED BY LINKEDLIST
		
		//to remove --poll()
		q.poll();
		System.out.println("after removal:"+ q);//2 is removed which is the first element
		//so this is FIFO
		
		//peek()--to retrive first element
		System.out.println(q.peek());
	}
}
