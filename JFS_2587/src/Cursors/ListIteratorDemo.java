package Cursors;
import java.util.ArrayList;
import java.util.ListIterator;
public class ListIteratorDemo {
	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
		al.add(1);
		al.add(2);
		al.add(3);
		
		ListIterator<Integer> li=al.listIterator();
		//ListIterator can travel both in forward direction and backward direction
		
		//forward traversal
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
		//reverse traversal
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
		
		/* - Methods: 
   			-hasNext(): returns a boolea true or false, checks if there is next element in the list
   			-next() : returns next element in the collection
   			-hasPrevious(): will check whether there is a element in the previous position
   			-previous(): will return previous element.  
*/
		

	}
	
	
	
}
