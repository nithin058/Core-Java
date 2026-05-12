package PreDefinedLibraries;

import java.time.LocalDate;
import java.time.Period;

public class PeriodDemo {
	public static void main(String[] args) {
		
		LocalDate start=LocalDate.of(2000, 1, 1);
		LocalDate end=LocalDate.now();
		System.out.println(start);
		System.out.println("*************************************");
		System.out.println(end);
		System.out.println("*************************************");
		Period period=Period.between(start, end);
		System.out.println("*************************************");
		System.out.println(period);
		System.out.println("*************************************");
		System.out.println(period.getYears());
		System.out.println("*************************************");
		System.out.println(period.getDays());
		System.out.println("*************************************");
		System.out.println(period.getMonths());
		System.out.println("*************************************");
	}
}
