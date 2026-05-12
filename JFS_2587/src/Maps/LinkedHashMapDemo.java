package Maps;
import java.util.Map;
import java.util.Map.Entry;
import java.util.LinkedHashMap;
public class LinkedHashMapDemo {
	public static void main(String[] args) {
		Map<Integer, String>lhm=new LinkedHashMap<>();
		
		lhm.put(34, "nithin");
		lhm.put(67, "pavan");
		lhm.put(3, "naveen");
		for(Entry<Integer, String> e:lhm.entrySet()) {
			System.out.println("entryset: "+ e);
		}
		/*entryset: 34=nithin
		entryset: 67=pavan
		entryset: 3=naveen*///--this is output here we got Insertion Order.
		System.out.println();
		for(Integer key:lhm.keySet()) {
			System.out.println("keyset :"+ key);
		}
		System.out.println();
		
		for(String values:lhm.values()) {
			System.out.println("values:"+ values);
		}
	}
}
