package Collectionframework;
import java.util.ArrayList;
public class ArrayListDemo {

	
	public static void main(String[] args) {
		ArrayList<String> arrList=new ArrayList<>();
		arrList.add("java full stack");
		arrList.add("python full stack");
		arrList.add("html");
		arrList.add("data analytics");
		arrList.add("data science");
		
		ArrayList<Integer> arrList1=new ArrayList<>();//if we give int it does not work
		arrList1.add(1);//bcoz int is primitive and primitive is not supported in ArrayList
		//so i gave wrapper classs Integer it works
		arrList1.add(2);
		arrList1.add(3);
		arrList1.add(4);
		arrList1.add(5);
		
		System.out.println(arrList1);
		for(Integer i:arrList1) {
			System.out.println(i);
		}
		
		System.out.println(arrList);
		
		for(String s:arrList) {  //for(String s:arrlist reference){System.out.print(String reference);}
			System.out.println(s);
		}
		
		for(int i=0;i<arrList.size();i++) {
			System.out.println(arrList.get(i));
		}
	}
}
