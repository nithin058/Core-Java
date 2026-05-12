package sets;
import java.util.LinkedHashSet;
import java.util.LinkedList;
public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();
		
		lhs.add(2);
		lhs.add(3);
		lhs.add(4);
		lhs.add(5);
		//no duplicates
		lhs.add(5);//duplicate and not inserted
		System.out.println(lhs);
		
		/*LinkedHashSet preserves the insertion order, it maintains the order
   		in which the elements are stored.
   		LinkedHashSet is slightly slower than HashSet, because
   		it provides insertion order.*/
	}
}
