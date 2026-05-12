package PreDefinedLibraries;

import java.util.Date;
public class DateDemo {

	public static void main(String[] args) {
		//Epoch date: January 1, 1970, 00:00:00
		//Create Date object. 
		//When Date is created with Date default constructor
		//it automatically takes current system time. 
		Date d1=new Date();
		System.out.println(d1);//output-Fri May 01 11:32:26 IST 2026
		//prints current date
		System.out.println("******************************************");
		//adding 11 days to epoch time 
		Date d2=new Date(1000000000);//in obj if we give value it adds that many seconds to Epoch date
		System.out.println(d2);//o/p-Mon Jan 12 19:16:40 IST 1970
		System.out.println("******************************************");
		//using getTime() method gives milliseconds from Epoch time
	    //getTime() method converts the date into milliseconds
		//Used for comparisions, calculations
		System.out.println(d1.getTime());
		System.out.println("******************************************");

		//setTime(); 
		// modify the existing date object
		//setTime(0) will set date to epoch time.
		d1.setTime(0);
		System.out.println(d1);//o/p-Thu Jan 01 05:30:00 IST 1970//5 30 bcoz according to indian standard time
		
		System.out.println("******************************************");
		
		// Future date object creation
		
		   Date currentDate = new Date(); 
		   Date futureDate= new Date(System.currentTimeMillis()+10000);
		   //System.currentTimeMillis()-->CurrentTime into MilliSeconds
		   System.out.println(futureDate);
		   
		   //Date comparision
		   
		   //before(Date date)
		   System.out.println(currentDate.before(futureDate));//o/p-true  checks current date comes before future date
		   
		   //after(Date date)
		   
		   System.out.println(futureDate.after(currentDate));//o/p-true
		   
		   //compare Dates using compareTo() method
		   //it returns negative value if date1 < date2
		   //returns zero if both dates are equal
		   // returns positive if date1 > date2 
		   
		   
		   System.out.println(currentDate.compareTo(futureDate));//-1 futuredate>currentdate so -1

		   
		   // equals(Object o)
		   
		   // checks if two dates are exactly equal
		   
		   Date today = new Date(); 
		   System.out.println(currentDate.equals(futureDate)); //false
		   
		   System.out.println(currentDate.equals(today));//true
		
		
	}
}
