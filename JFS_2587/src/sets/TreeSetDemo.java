package sets;
import java.util.Set;
import java.util.TreeSet;
public class TreeSetDemo {
	public static void main(String[] args) {
		//maintains sorting internally
		
		TreeSet<Integer> ts=new TreeSet<Integer>();
		//or
		//Set<String> tSet = new TreeSet<>();
		ts.add(2);
		ts.add(45);
		ts.add(4);
		ts.add(3);
		ts.add(1);
		ts.add(13);
		ts.add(5);
		
		//Collections.sort
		System.out.println(ts);
		//[1, 2, 3, 4, 5, 13, 45]--output
		//it is sorted internally
	}
}
