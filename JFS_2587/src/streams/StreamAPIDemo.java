package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIDemo {
	public static void main(String[] args) {
		
		//step1:create a collection
		//we can pass arrays into a ArrayList by using Arrays.asList(----);-->passing elements
		List<Integer> numList=Arrays.asList(1,2,3,5,7,9,4,6);
		//converting arrays to list -->Arrays.asList()-->this is a shortcut to create ArrayList.
		System.out.println("******************************************");
		
		
		//step2: create a stream Object by using stream()
		//whichever class inheriting collection will have internally stream() method
		//(numList--List which inherits collection so it has stream() method internally.
		numList.stream().filter(n->n%2==0).forEach(n->System.out.println(n));
		//here filter(n->n%2==0)-->it is the condition by which we do filtering here filter(condition)
		//filter(int or any datatype-operation)
		//if it returns true it passes to next operation
		//->this is lamda expression  they are used more in streams
		//forEach-->To process each element one by one //used with lamda expressions
		
		//filter--intermediate operation
		//forEach--Terminal Operation
		
		//n-integer , s-for String
		
		List<String> namesList=Arrays.asList("Nithin","pav","nave","kti","bhuvan");
		
		List<String> filteredList=
				namesList.stream().filter(s->s.length()>3).collect(Collectors.toList());
		
		System.out.println(filteredList);
		
		System.out.println("******************************************");
		
		for(String s:filteredList) {
			System.out.println(s);
		}
		
		//Collect()--collects all the filtered objects and 
		//it will create a List or Set with those filtered objects
		//Collectors.toList()--collected ones(Collectors) goes to list
		//as collect does not print . it only collects 
		//we create a List()(since converted to List using Collectors.toList()) 
		//called Filteredlist and we print it 
	}
}
