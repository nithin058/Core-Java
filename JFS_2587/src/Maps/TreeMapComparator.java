package Maps;
import java.util.TreeMap;

import Sorting.IdComparater;

import java.util.Map;
import java.util.Map.Entry;
public class TreeMapComparator {
	public static void main(String[] args) {
		Map<Course1,String> c1list=new TreeMap(new NameComparator());
		
		c1list.put(new Course1(26, "java", 50000), "JFS");//((obj),String)
		c1list.put(new Course1(15, "python", 60000), "PFS");
		c1list.put(new Course1(23, "javafullstack", 90000), "DS");
		c1list.put(new Course1(20, "data analytics", 70000), "Testing");
		
		for(Entry e:c1list.entrySet()) {
			System.out.println(e);
		}
		
	System.out.println("******************************************");
		
		for(Course1 c:c1list.keySet()) {
			System.out.println(c);
		}
		
		System.out.println("******************************************");
		
		for(String v:c1list.values()) {
			System.out.println(v);
		}
	}
}
