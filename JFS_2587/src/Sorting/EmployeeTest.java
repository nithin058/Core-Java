package Sorting;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
public class EmployeeTest {	
	public static void main(String[] args) {
		Employee e1=new Employee(5,"nithin",50000.0);
		Employee e2=new Employee(7,"chethan",70000.0);
		Employee e3=new Employee(8,"jathin",80000.0);
		Employee e4=new Employee(59,"puthin",90000.0);
		
		ArrayList<Employee> empList=new ArrayList<>();
		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);
		
		//do sorting using Collections.sort
		Collections.sort(empList);//does sorting
		
		for(Employee e:empList) {
			System.out.println(e);//sorted list
		}
		
		
	}
}
