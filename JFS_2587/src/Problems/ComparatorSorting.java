package Problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorSorting {
	public static void main(String[] args) {
		ArrayList<Integer> l=new ArrayList<>();
		
		l.add(40);
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(15);
		
	Collections.sort(l,(a,b)->a-b);//a-b if negative a first -->ascending order
	//if positive b first
	//40-10=30 positive--> 10 first 
	System.out.println("ascending:"+ l);
	
	Collections.sort(l,(a,b)->b-a);//Descending order
	System.out.println("descending:"+ l);
	
	}
}
