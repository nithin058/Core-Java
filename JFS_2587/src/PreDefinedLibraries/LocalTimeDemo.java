package PreDefinedLibraries;

import java.time.Duration;
import java.time.LocalTime;

public class LocalTimeDemo {
	public static void main(String[] args) {
		LocalTime now=LocalTime.now();
		System.out.println(now);
		System.out.println("*************************************");
		
		LocalTime customtime=LocalTime.of(12, 30, 40);
		System.out.println(customtime);
		System.out.println("*************************************");
		
		LocalTime before20min=now.minusMinutes(20);
		System.out.println(before20min);
		System.out.println("*************************************");
		LocalTime afterHours = now.plusHours(2);
		System.out.println(afterHours);
		System.out.println("*************************************");
		
		LocalTime start=LocalTime.of(10, 30);
		LocalTime end=LocalTime.of(12, 30);
		
		Duration duration=Duration.between(start, end);
		System.out.println(duration);
		System.out.println("*************************************");
		System.out.println("to hours:"+duration.toHours());
		System.out.println("*************************************");
		System.out.println("to minutes:"+duration.toMinutes());
		System.out.println("*************************************");
		
	}
}
