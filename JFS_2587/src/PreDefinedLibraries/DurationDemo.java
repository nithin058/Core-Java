package PreDefinedLibraries;

import java.time.Duration;
import java.time.LocalTime;

public class DurationDemo {
	public static void main(String[] args) {
		LocalTime start=LocalTime.of(10,0);//LocalTime.of(hours,minutes)
		//LocalTime.of(12,30)-->12:30
		LocalTime end=LocalTime.of(12, 30);
		System.out.println(start);
		System.out.println(end);
		System.out.println("***********************************************");
		Duration duration=Duration.between(start, end);
		//“Calculate time difference from start → end”
		System.out.println(duration);//PT2H30M
		System.out.println("***********************************************");
		
		System.out.println("in hours:"+ duration.toHours());
		System.out.println("***********************************************");
		System.out.println("in minutes:"+duration.toMinutes());
		System.out.println("***********************************************");
	}

}
