package Collectionframework;

import java.util.ArrayList;//first we should import this util package
//util.ArrayList

public class CollectionFrameDemo {
	
	public static void main(String[] args) {
   String [] countriesArray=new String[3];
   //here we created array but if we give more value like more than 3(which is the size of array)
   //we get exception indexoutofbounds.
   
   //so we have COLLECTIONFRAMEWORK
   //IT HAS DEFAULT 10 SIZE AND IT INCREASES ITS SIZE WHENEVER WE ADD NEW
   
   ArrayList countryList=new ArrayList();
   //this is dynamic or we can say growable array
   countryList.add("Usa");//we add objects using add method
   countryList.add(3);
   countryList.add(true);
   countryList.add(true);//we can also have duplicate values
   countryList.add(null);//we can also store null values.
   //here i stored different datatypes it does not give wrong
   //so it also allows heterogeneous data(different data)
   //But Array only accepts only one type of data
   
   //we can also typesafe this ArrayList
   //ArrayList<String> AL=new ArrayList<>();
   
   //ArrayList implements List,RandomAccess,Clonable,java.io.serializable.
   
   //to display all the values using for loop
  /* for(String c:countryList) {
	   System.out.println(c);---this for loop prints the arraylist elements. for string 
   }*/
   
   //in which order we gave data in that data only the data will be displayed in output
   //Arraylist used in search operations
   
	}
}
