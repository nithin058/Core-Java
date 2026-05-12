package Sorting;
import java.util.ArrayList;
public class ArrayListDemo1 {
	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList<String>();
		al.add("nithin");
		al.add("pavan");
		al.add("bhuvan");
		al.add("charan");
		al.add("naveen");
		
		System.out.println(al);
		
		al.set(2, "pkp");//set replaces with that index
		System.out.println("after set:"+ al);
		
		al.add(1, "pavan1");//add adds at  that index it does not replace
		System.out.println("after addingwith index:"+ al);
		
		al.remove("nithin");
		System.out.println("after remove:"+ al);
	}
}
