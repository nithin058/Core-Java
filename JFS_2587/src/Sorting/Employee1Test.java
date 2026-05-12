package Sorting;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class Employee1Test {
	public static void main(String[] args) {
		ArrayList<Employee1> al=new ArrayList<>();
		
		// create employee objects
		Employee1 e1 = new Employee1(122, "Sujith", 200000);
		Employee1 e2 = new Employee1(22, "Abhishek", 100000);
		Employee1 e3 = new Employee1(146, "Zen", 10000);
		Employee1 e4 = new Employee1(103, "Kumar", 300000);
		
		// add emp objects to arraylist
		al.add(e1);
		al.add(e2);
		al.add(e3);
		al.add(e4);
		
		Collections.sort(al,new IdComparater());
		//new IdComparater()--creates obj for id comparator
		//“Sort empList using IdComparator”
		/*Syntax:Collections.sort(list, comparator);*/
		
		//Ascending order
		
		for(Employee1 e:al) {
			System.out.println(e);
		}
		System.out.println("**************************************");
		Collections.sort(al,new IdComparater().reversed());//reversed sorts from high to low
		//descending order
		for(Employee1 e:al) {
			System.out.println(e);
		}
		
		//compare with names
		System.out.println("**************************************");
		Collections.sort(al,new NameComparator());
		
		for(Employee1 e:al) {
			System.out.println(e);
		}
		
	}
}
