package Maps;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class TreeMapDemo {
	public static void main(String[] args) {
		Map<Integer,String> tm=new TreeMap<>();
		
		tm.put(45, "nithin");
		tm.put(35, "jathin");
		tm.put(25, "putin");
		tm.put(40, "naveen");

		for(Entry<Integer, String> e:tm.entrySet()) {
			System.out.println("entryset:"+ e);
			System.out.println(e.getKey()+"->"+ e.getValue());
		}
		/*entryset:25=putin
		entryset:35=jathin
		entryset:40=naveen
		entryset:45=nithin*///--this is output means it is sorted so TreeMap useful for Sorting
		
		System.out.println();
		for(Integer key:tm.keySet()) {
			System.out.println("keyset:"+ key);
		}
		System.out.println();
		
		for(String values:tm.values()) {
			System.out.println("values :"+ values);/*String based on ascii values they are sorted*/
		}
		
		
	}
}
