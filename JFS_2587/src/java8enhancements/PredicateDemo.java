package java8enhancements;
import java.util.function.Predicate;
import java.util.function.BiPredicate;
//import java.util.function.Predicate; import this for functional programming
public class PredicateDemo {
	public static void main(String[] args) {
		//test whether a number is +ve or -ve
		
		//implement predicate using lamda expression
		
		Predicate<Integer> isPositive=(num)-> num>0;//test method implementation 
		//<Integer> we need to specify what datatype 	//as it has arguements
		//Predicate<Integer>---Integer is input we are giving
		
		System.out.println(isPositive.test(100));
		System.out.println(isPositive.test(-10));
		
		BiPredicate<String,String> firstCharEquals=(str1,str2)->
		{
			char c1=str1.charAt(0);
			char c2=str2.charAt(0);
			return c1==c2;
		};//---as i am having more than one line implementation 
		//i am using {}; instead of ;
		
		System.out.println(firstCharEquals.test("hyderabad","chennai"));
		System.out.println(firstCharEquals.test("cochin","chennai"));
	}
}
