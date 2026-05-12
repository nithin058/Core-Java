package PreDefinedLibraries;
/*👉 This program does 2 opposite operations:
Convert Date → String (Formatting)
Convert String → Date (Parsing)*/
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatDemo {
/*
LocalDateTime → date + time
DateTimeFormatter → format control
format() → object → string
parse() → string → object
*/
	public static void main(String[] args) {
		LocalDateTime now=LocalDateTime.now();//LocalDateTime-->Stores date + time
		System.out.println(now);//2026-05-01T11:53:09.887161900-->thiss is not String
		//it is dateTime Object
		System.out.println("********************************");
		
		//DateTimeFormatter-->In what format should I display or read the date?”
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		System.out.println(formatter);
		System.out.println("********************************");
		//Format (Convert Date → String)
		String formatted=now.format(formatter);//now(DateTime Object) converted to String(using format)
		System.out.println(formatted);
		
		//Before Formatting-->now = 2026-05-01T11:45:30
		//After Formatting -->now --> formatted = "01-05-2026 11:45:30"
		//machine format-->Human format
		System.out.println("********************************");
		String input = "15-04-2026 11:30:00";//normal String
		
		//Parse ->(Convert String → Date)
		LocalDateTime parsed=LocalDateTime.parse(input,formatter);
		System.out.println(parsed);
		System.out.println("********************************");
	}
}
