package java8enhancements;

public class LamdaFunctionDemo {//implements MyIface
	
	/*public void face(){
	 * System.out.println();
	 }
	 */

	
	public static void main(String[] args) {
		
		//without Implementing the interface 
		//i used the Lamda function 
		//interface ref=()-> System.out.println(); method parenthesis which we want to implement and ->(Lamda Function) and Abstract Method Implementation
		MyIface i=()->System.out.println();//Lamda Function
		
		//to call the Method
		//interface ref(i).methodname(face)
		i.face();
	}
}
