package Cursors;
import java.util.ArrayList;
import java.util.Iterator;
public class CursorsDemo {
	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
		al.add(2);
		al.add(3);
		al.add(4);
		al.add(5);
		 for(Integer a:al) {
			 System.out.println(a);
		 }
		 
		//Iterator
		//get the Iterator object
		//iterator() method returns an object of Iterator
		 Iterator<Integer> it=al.iterator();
		 
		 while(it.hasNext()) {
			 
			 if(it.next().equals(3)) {
				 it.remove();
			 }
		 }
		 System.out.println(al);
		 /*   hasNext() - returns a boolean value true or false,  returns true if object exists in the list else false
    next() - returns next element in the collection
    remove() - removes an element from the collection. 
   - Iterator traverses/moves only in the forward direction. 
*/
	}
}
