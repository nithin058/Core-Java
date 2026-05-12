package Collectionframework;
import java.util.ArrayList;
public class EmployeeTest {
	
	
	public static void main(String[] args) {
		//create employee objects
		//give object as datatype for ArrayList
		//As collection framework works on group of objects
		Employee e1=new Employee(2,"nithin",5000.0);
		Employee e2=new Employee(4,"chethan",6000.0);
		Employee e3=new Employee(5,"puthin",7000.0);
		Employee e4=new Employee(6,"jathin",9000.0);
		
		ArrayList<Employee> empList=new ArrayList<>();
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);
		
		for(Employee e:empList) {
			System.out.println(e);
			//by default it prints Collectionframework.Employee@6f539caf
			//we override the toString() and give return as our type(concatenate the variables-
			//-which is considered as String we want to print)
			
			//the overridden method will be printed (converting object to String);
		}
	}
}
