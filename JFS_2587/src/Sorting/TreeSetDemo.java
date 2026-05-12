package Sorting;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {
	public static void main(String[] args) {
		// create employee objects
		Employee1 e1 = new Employee1(122, "Sujith", 200000);
		Employee1 e2 = new Employee1(22, "Abhishek", 100000);
		Employee1 e3 = new Employee1(146, "Zen", 10000);
		Employee1 e4 = new Employee1(103, "Kumar", 300000);

		// add emp objects to arraylist
		Set<Employee1> empSet = new TreeSet<>(new NameComparator());
		//Create a TreeSet of Employee objects and sort them using NameComparator
		//TreeSet does sorting internally
		//but here we r giving Employee1
		//java does not know how to compare with id or name or salary
		//so we give new NameComparator() so that it compares using name
		//"Compare employees by their names"
		empSet.add(e1);
		empSet.add(e2);
		empSet.add(e3);
		empSet.add(e4);
		
		for(Employee1 e:empSet) {
			System.out.println(e);
		}
	}
}
