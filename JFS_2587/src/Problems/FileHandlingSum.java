package Problems;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileHandlingSum {


/*
 * QUESTION:
 * Read integers from a file and calculate sum.
 * Handle checked exceptions properly.
 */
	public static void main(String[] args) {
		
		int sum=0;
		try {
		File f=new File("fil.txt");
		Scanner s;
		
			s = new Scanner(f);
			while(s.hasNextInt()) {
				sum+=s.nextInt();
			}
			s.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
		System.out.println(sum);
		}
		
	}
}
