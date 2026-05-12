package Problems;
import java.util.HashMap;
import java.util.Map.Entry;
public class HighestFreq {
	public static void main(String[] args) {
		int [] arr= {5,7,6,5,6,8,9,5,6,7,9,6};
		
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		
		for(int num:arr) {
			if(map.containsKey(num)) {
				
				map.put(num, map.get(num)+1);
			}
			else {
				map.put(num, 1);
			}
		}
		int maxFreq=0;
		int maxValue=0;
		for(Entry<Integer,Integer> entry:map.entrySet()) {
			
			if(entry.getValue()>maxFreq) {
				maxFreq=entry.getValue();
				maxValue=entry.getKey();
			}
		}
		System.out.println("maxFreq:"+ maxFreq);
		System.out.println("Value  with maxFreq:"+ maxValue);
			
	}
}
