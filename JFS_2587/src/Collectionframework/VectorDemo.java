package Collectionframework;
import java.util.Vector;//import vector from util package

public class VectorDemo {
	public static void main(String[] args) {
		Vector<Integer> v=new Vector<>();
		v.add(null);
		v.add(2);
		v.add(3);
		
		v.addFirst(2);
		v.addLast(null);
		
		System.out.println(v);
		
		v.removeLast();
		
		System.out.println(v);
		
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		
		for(Integer v1:v) {
			System.out.println(v1);
		}
	}
}
