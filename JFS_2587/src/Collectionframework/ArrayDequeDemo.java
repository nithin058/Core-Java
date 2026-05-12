package Collectionframework;
import java.util.ArrayDeque;
import java.util.Deque;
public class ArrayDequeDemo {
	public static void main(String[] args) {
		//create a Deque
		//ArrayDeque is implementation of deque interface(obj cant be created)
		//u can give deque reference of even arraydeque reference
		Deque<Integer> ad=new ArrayDeque<>();
		//add elements
		ad.add(2);
		ad.addFirst(3);
		ad.addLast(4);
		ad.offer(5);
		ad.offerFirst(6);
		ad.offerLast(7);
		System.out.println(ad);
		/*methods--add(),addfirst(),addlast(),offer(),offerfirst(),offerlast()
		 To add
		 */
		
		//access elements
		//peekfirst(),peeklast()
		
		System.out.println("first element:" +ad.peekFirst());
		System.out.println("Last element:" + ad.peekLast());
		
		//to remove the elements
		//poll(),pollfirst(),polllast()
		System.out.println("remove from front:"+ ad.pollFirst());
		System.out.println("remove from last/rear: "+ ad.pollLast());
		//--these are queue operations
		
		//as arraydeque can also perform stack operations
		//STACK OPERATIONS
		System.out.println("*****************************************Stack");
		ad.push(8);
		System.out.println(ad);
		System.out.println(ad.pop());
		System.out.println(ad.peek());//removes last element --LIFO BCOZ STACK
		System.out.println("*****************************************Queue");
		//queue operations:
		ad.offer(4);
		ad.offer(6);
		ad.pop();
		System.out.println(ad);
	}
}
