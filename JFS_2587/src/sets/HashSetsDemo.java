package sets;
import java.util.HashSet;//import hashset for this
import java.util.Iterator;
public class HashSetsDemo {
	public static void main(String[] args) {
		 HashSet<String> hs=new HashSet<String>();
		  hs.add("nithin");
		  hs.add("jathin");//adding
		  hs.add("puthin");
		  hs.add("nivin");
		  hs.add("nivin");//no duplicates
		  //it will not add duplicates
		  
		  System.out.println(hs.contains("nivin"));//contains()
			//contains() method check whether the object is
			 // present in the set or not.
		  
		  System.out.println(hs.isEmpty());//isEmpty(); returns true if empty
		  
		  System.out.println(hs);
		  
		  hs.remove("nivin");// remove() to remove an object from set
		  System.out.println(hs);
		  
		  /*hs.clear();*/
			//clear() will removes all the elements from the Set
		  System.out.println(hs);
		  
		  //iterator() to iterate the elements of HashSet
		  
		  Iterator<String> it =hs.iterator();
		  
		  while(it.hasNext()) {
			  System.out.println(it.next());
		  }
		  
		  //obj array to integer array conversion
		  //Object bcoz set uses obj so we using obj array
		  
		  Object[] objarr=hs.toArray();
		  /*numSet is a Set<String>
			toArray() converts the set elements into an array
			But it returns Object[], not String[]*/
		  
		  String[] strings=new String[objarr.length];//step 2 : create String array
		  /*Here you create a new String array with the same size.
			If objArray.length = 3
			Then:
			Strings = new String[3];
			Initially:
			Strings = [null, null, null]*/
		  //Step 3: copy elements from obj arr to strings
		  for(int i=0;i<objarr.length;i++) {
			  strings[i]=(String) objarr[i];//typecast it into String to convert
			  /*Each element in objarr is copied into strings
				Since objarr is of type Object[], you must convert each element to String*/
		  }
		  
		  for(String s:strings) {
			  System.out.println(s);
		  }
		  
		  
		  
		  
	
	}
}
