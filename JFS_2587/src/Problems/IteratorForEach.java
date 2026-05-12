package Problems;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Iterator;
import java.util.Map;

public class IteratorForEach {
	public static void main(String[] args) {
		
		HashMap<Integer, String> m=new HashMap<Integer, String>();
		m.put(1, "c++");
		m.put(2,"java");
		m.put(3, "python");
		
		for(Integer key:m.keySet()) {
			System.out.println(key);
		}
		 
		System.out.println("*********************************");
		
		for(String value:m.values()) {
			System.out.println(value);
		}
		System.out.println("*********************************");
		for(Entry<Integer,String> e:m.entrySet()) {
			System.out.println(e.getKey() +  e.getValue());
			System.out.println(e);
		}
		System.out.println("*********************************");
		m.forEach((Integer,String)->{//(key,value) also works
			System.out.println(Integer + String);
		});
		
		System.out.println("*********************************");
		Iterator<Entry<Integer,String>> it=m.entrySet().iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
	}
}
