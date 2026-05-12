package PreDefinedLibraries;

import java.time.LocalDateTime;

public class LocalDateTimeDemo {
	public static void main(String[] args) {
		//Current date and time
		LocalDateTime now=LocalDateTime.now();
		System.out.println(now);
		System.out.println("*************************************");
		
		LocalDateTime customdatetime=LocalDateTime.of(2026, 03, 12, 5, 50);
		System.out.println(customdatetime);
		
		System.out.println("*************************************");
		
		//adding and subtracting
		LocalDateTime yesterday=now.minusDays(4).minusHours(4);
		System.out.println(yesterday);
		System.out.println("*************************************");
		
		//extract values
		System.out.println(now.getHour());
		System.out.println("*************************************");
		System.out.println(now.getMinute());
		System.out.println("*************************************");
	}
}
