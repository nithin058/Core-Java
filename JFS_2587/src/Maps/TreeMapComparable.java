package Maps;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
public class TreeMapComparable {
	public static void main(String[] args) {
		
		Map<Course,String> clist=new TreeMap<>();
		
		clist.put(new Course(26, "java", 50000), "JFS");//((obj),String)
		clist.put(new Course(15, "python", 60000), "PFS");
		clist.put(new Course(23, "javafullstack", 90000), "DS");
		clist.put(new Course(20, "data analytics", 70000), "Testing");
		
		for(Entry e:clist.entrySet()) {
			System.out.println(e);
		}
		
		System.out.println("******************************************");
		
		for(Course c:clist.keySet()) {
			System.out.println(c);
		}
		
		System.out.println("******************************************");
		
		for(String v:clist.values()) {
			System.out.println(v);
		}
			
	}
}
