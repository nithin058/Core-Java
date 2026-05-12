package java8enhancements;
import java.util.function.*;
public class FunctionDemo {
	public static void main(String[] args) {
		
		//Transform the input
		//or takes the input and transforms it
		Function<String,String> stringCaseConversion=
				(str)->str.toUpperCase();//-->might be return type
				//Function<String,String>---here 1 String is input and another String Return type
				//thats why we give only one input in method-->(str)
		//function is interface name and we are using interface ref and doing lamda expression to implement method(apply())
		System.out.println(stringCaseConversion.apply("hyderabad"));
		//Function is mainly used to transform the data
		
		
		Function<Integer,Integer> multiplyby2=
				(a)->a*2;//or return return a*2;
				
				System.out.println(multiplyby2.apply(1000));
	
	
	}
}
