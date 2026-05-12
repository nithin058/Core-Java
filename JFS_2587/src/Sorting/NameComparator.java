package Sorting;

import java.util.Comparator;

public class NameComparator implements Comparator<Employee1> {
	public int compare(Employee1 e1,Employee1 e2) {
		return e1.getName().compareToIgnoreCase(e2.getName());
	}
}
