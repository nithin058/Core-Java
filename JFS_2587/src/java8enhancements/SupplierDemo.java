package java8enhancements;
import java.util.Random;
import java.util.function.*;
public class SupplierDemo {
	public static void main(String[] args) {
		
		//Supplier Interface Implementation
		//it has method:
		 //t get();

		Supplier<Integer> randomNumberSupplier= //get() takes no argument
				()->new Random().nextInt(100);//-->returns a value of type T
				
				System.out.println("random number from 0-100:"+randomNumberSupplier.get());
	}
}
