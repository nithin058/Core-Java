package Maps;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
public class HashMapDemo {
	public static void main(String[] args) {
		HashMap<String,String> hm=new HashMap<>();//<String,String>--key value datatypes
		hm.put("567","nithin");
		hm.put("789", "pavan");
		hm.put("786", "bhuvan");//added key value pairs using put
		/*Entries set: 786=bhuvan
		Entries set: 567=nithin
		Entries set: 789=pavan*///---this is output and Insertion order is not there
		
		//Entryset--to retreive  Entry from set of entries
		//Entry is not directly available it belongs to Map interface. so java does not know what entry is
		for(Entry<String, String> e :hm.entrySet()) {
			System.out.println("Entries set: "+ e);
		}
		//HashMap does not maintain insertion order
		//if u need insertion order and if u need unique elements ---then we use --LINKEDHASHMAP
		
		//Keyset---retrieve keys
		System.out.println();
	for(String key:hm.keySet()) {
		System.out.println("Keyset: "+ key);
	}
	
	System.out.println();
	
	//Values
	for(String values:hm.values()) {
		System.out.println("values :"+ values);
	}
	}
}
