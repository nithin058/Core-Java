package Collectionframework;
import java.util.LinkedList;

public class LinkedListdemo {
	public static void main(String[] args) {
		LinkedList<String> l=new LinkedList<>();
		//LinkedList implements List,Queue,Deque
		l.add("nithin");
		l.add("pavan");
		l.add(null);
		l.add("pavan");//Allows duplicates and nulls
		l.add(1,"Mango");//add() adds the element at the given index. we gave l.add(1,"mango"); 
		//1 is index and mango added in index 1
		
		l.addFirst("bhuvan");
		l.addLast("kireeti");
		System.out.println(l);
		
		l.removeFirst();
		l.removeLast();
		
		//set() replaces element at given index. 
		l.set(2, "Grapes");
		System.out.println(l);
		
		
		//get(index) retrieves element at given index
		System.out.println(l.get(2));
		/*provides methods like
		 -addFirst()
	 	-addLast()
	 	-removeFirst()
	 	-removeLast()*/
		//these methods are not present in ArrayList
		
		// LinkedList maintains insertion order.

	}
}
