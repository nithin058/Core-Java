package Problems;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class DuplicateRemovingusingSet {
	public static void main(String[] args) {
		
		int [] arr= {1,2,2,3,4,3,4,5,6};
		
		HashSet<Integer> hs=new HashSet<Integer>();
		
		for(int s:arr) {
			hs.add(s);
		}
		System.out.println(hs);
		
		LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();
		
		for(int s:arr) {
			lhs.add(s);
		}
	System.out.println(lhs);
	}
	
	
}
