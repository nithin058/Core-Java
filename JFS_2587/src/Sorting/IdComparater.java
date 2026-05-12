package Sorting;

import java.util.Comparator;

public class IdComparater implements Comparator<Employee1> {
	public int compare(Employee1 o1,Employee1 o2) {
		return Integer.compare(o1.getId(),o2.getId());
	}
/*if(o1.getId() < o2.getId()) {
    return -1;
}
else if(o1.getId() > o2.getId()) {
    return 1;
}
else {
    return 0;
}*/

}
