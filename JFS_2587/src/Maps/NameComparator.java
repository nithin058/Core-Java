package Maps;

import java.util.Comparator;

public class NameComparator implements Comparator<Course1> {
	public int compare(Course1 c1,Course1 c2) {
		return c1.coursename.compareToIgnoreCase(c2.coursename);
	}
}
