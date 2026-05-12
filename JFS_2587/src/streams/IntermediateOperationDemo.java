package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateOperationDemo {
	public static void main(String[] args) {
		//step 1: create Collection
		List<Integer> numbers=
				Arrays.asList(100,20,250,20,30,1,200,250);
		//converting arrays to list -->Arrays.asList()-->this is a shortcut to create ArrayList.
		
		//create a pipeline and performing operations
		//at last collecting them
		List<Integer> evenNumbers=
				numbers.stream().filter(n->n%2==0).distinct().sorted().collect(Collectors.toList());
		//distinct()--only takes unique values.-->if same no. come again it rejects that no.
		//sorted()--it sorts the list
		//collect()-to collect and store them in form of a list or st-->(Collectors.ToList())
		
		System.out.println(evenNumbers);//--only unique integers comes bcoz we used distinct()
	}
}
