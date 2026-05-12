package Cursors;
import java.util.Vector;
import java.util.Enumeration;
public class EnumerationDemo {
	public static void main(String[] args) {
		Vector<String> v=new Vector<>();
		v.add("nithin");
		v.add("pavan");
		v.add("naveen");
		
		for(String v1:v) {
			System.out.println(v1);
		}
		
		Enumeration<String> e=v.elements();
		
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		/*Methods: 
   		-hasMoreElements() : return true if elements exist, else false. 
   		-nextElement() : returns the next element in vector
*/
}
}
