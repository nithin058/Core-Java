package PreDefinedLibraries;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
public class SimpleDateFormatDemo {
/*format()
👉 This method:
Takes Date object
Converts it into String
Applies your pattern*/
public static void main(String[] args) throws ParseException {
		
		Date currentDate = new Date();
		System.out.println(currentDate);//Fri May 01 12:49:10 IST 2026-->Date object 
		
		SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
		String formattedDate1 = sdf1.format(currentDate);
		System.out.println(formattedDate1);//01-05-2026
		
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		String formattedDate2=sdf2.format(currentDate);
		System.out.println(formattedDate2);//01/05/2026 12:49:10
		
		
		SimpleDateFormat sdf3 = new SimpleDateFormat("EEEE, MMMM dd,yyyy"); 
		String formattedDate3= sdf3.format(currentDate);
		System.out.println(formattedDate3);//Friday, May 01,2026
		
		
		//parse()  - converts a String to Date
		
		String dateString ="15-04-2026";
		Date parsedDate= sdf1.parse(dateString);//Converts String → Date object
		System.out.println(parsedDate);
		
		
		
		
	}
}
