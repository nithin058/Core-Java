package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TerminalOperationsDemo {
	public static void main(String[] args) {
		
		
		List<Integer> numbers=
				Arrays.asList(100,25,3,3,5,200,1,200,5);
		
		//forEach: Used for iterating the elements
		numbers.stream().forEach(n->System.out.println(n));
		
		//collect() - Used to convert stream into a Collection
		Set<Integer> oddSet=numbers.stream().filter(n->n%2!=0).collect(Collectors.toSet());
		//set gives only unique values
		System.out.println(oddSet);//--[1, 3, 5, 25]--only unique values
		
		List<Integer> oddList=numbers.stream().filter(n->n%2!=0).collect(Collectors.toList());
		System.out.println(oddList);//--[25, 3, 3, 5, 1, 5]--duplicate and unique both are there
		
		//reduce(): Used to combine all elements of a Stream into a Single Unit 
		
		int sum=numbers.stream().reduce(0,(a,b)->a+b);
		System.out.println(sum);
		//reduce(0,(a,b)->a+b)--> 0 is initial value 
		//like result=0, (a,b)will be---(0,next element) and a+b==0+100
		//now a=100 and b is next element--> a+b=100+20.... and goes on till the list
	}
}
