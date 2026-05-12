package java8enhancements;
import java.util.function.*;
public class ConsumerDemo {
	//it has method called accept() method
	//it takes input but it does not return any value--(void)
	//
	public static void main(String[] args) {
		Consumer<String> printMessage=(str)->System.out.println(str);
		
		
		//Consumer has no return type --> void
		//so write direct method to print  we should not print it with System.out.println(printMessage.accept("Hyderabad"));
		//bcoz it is void return type 
		printMessage.accept("Hyderabad");
	}
	

}
