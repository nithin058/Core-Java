package Problems;
import java.util.HashMap;
public class FreqUsingHashMap {
	public static void main(String[] args) {
		
		int [] arr= {1,2,1,2,5,3,4,3,2};
		
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		
		for(int m:arr) {
			
			if(map.containsKey(m)) {//checks map has 1 no 
				//it goes to else block--else:(1,1)
				//next checks 2 then also false
				//it goes to else block 
				//and next it checks 1 it saw 1 already--containskey--true
				//now map.put(num,map.get(num)+1)-->(1,1+1)
				//(1=2)
				map.put(m, map.get(m)+1);
				
			}else {
				map.put(m, 1);
			}
		}
		System.out.println(map);
	}
}
