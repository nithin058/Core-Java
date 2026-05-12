package strings;

public class StringBuilderDemo {
	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Codegnan");//for sringbuilder take like this input
		
		//we can add inside it is mutable
		//mutable strings--StringBuffer, StringBuilder
		sb.append("Hyderabad");
		System.out.println("after appending:"+sb);
		sb.insert(5, "java");
		System.out.println("after inserting:"+sb);
		sb.replace(6, 9, "no");
		System.out.println("after replacing:"+ sb);
		sb.delete(6, 9);
		System.out.println("after deleting:"+sb);
		/* 1. StringBuffer is synchronized or threadsafe.
    		StringBuilder is not synchronized or not threadsafe.  
    
 		2. Performance of StringBuffer is slower because of synchronization
    		overhead. 
    		StringBuilder is faster than StringBuffer as there is no 
    		synchronization overhead.*/
		
		//StringDemo
		String s="Hyderabad";
		s=s.concat("codegnan");
		System.out.println(s);
	
	
	}
}
