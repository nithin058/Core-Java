package PreDefinedLibraries;

import java.time.LocalDate;

public class LocalDateDemo {
	public static void main(String[] args) {
		//To get current date or system date
		LocalDate today=LocalDate.now();
		System.out.println(today);
		System.out.println("*************************************");
		// get individual fields
		System.out.println(today.getDayOfMonth());
		System.out.println("*************************************");
		System.out.println(today.getDayOfYear());
		System.out.println("*************************************");
		System.out.println(today.getYear());
		System.out.println("*************************************");
		
		 //add or substract days - creates new LocalDate objects
		LocalDate nextweek=today.plusDays(7);
		
		System.out.println(nextweek);
		System.out.println("*************************************");
		LocalDate lastmonth=today.minusMonths(1);
		System.out.println(lastmonth);
		System.out.println("*************************************");
		
		 // create specific date by passing yeare, month and day
		LocalDate customdate=LocalDate.of(2025, 04, 15);
		System.out.println(customdate);
		System.out.println("*************************************");
	}
}
