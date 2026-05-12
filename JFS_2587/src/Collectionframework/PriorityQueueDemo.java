package Collectionframework;
import java.util.PriorityQueue;
public class PriorityQueueDemo {
	public static void main(String[] args) {
		//small --get higher priority in priority queue
		
		PriorityQueue<Integer> pq=new PriorityQueue<>();
		pq.add(3);
		pq.add(5);
		pq.add(2);//2 small so highest priority
		
		System.out.println(pq);
		//[2, 5, 3] output ---here 2 is first because 2 is highest priority(small no.)
		
		pq.poll();
		System.out.println(pq.peek());
		System.out.println(pq);//poll() removes highest priority
		
	}
}
