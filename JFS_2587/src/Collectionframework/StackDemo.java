package Collectionframework;
import java.util.Stack;//import stack from util
public class StackDemo {

	public static void main(String[] args) {
		Stack<Integer> s=new Stack<>();
		s.add(2);
		s.push(100);//push adds element in stack
		s.push(3);
		s.push(200);
		s.push(44);
		
		System.out.println("Before Pop: "+s);
		
		Integer poppedElement = s.pop();//pops element(last element)
		System.out.println("Popped element: "+ poppedElement);
		
		System.out.println("After Pop: "+s);
		
	}
}
