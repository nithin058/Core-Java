package Collectionframework;
//create constructor and pass arguement
//and pass string obj
public class StringPrinter {
	String myString;
	
	StringPrinter(String myString){
		this.myString=myString;
	}
	public void print() {
		System.out.println(myString);
	}
	 //GENERIC CLASSS- is a class which takes any type of datatype.
	//support any datatype or alllow all the types
	//we should keep after class name-->  <T>. we can take any letter but  t taken because we say it as type of the class
	//so now it becomes generic class.
	//T---variable that represent any type
	//T t;---it can be anything(any datatype)
}
