package IOstreams;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriterDemo {
	
	public static void main(String[] args) {
		try(PrintWriter pw=new PrintWriter(new FileWriter("file.txt"))){
			
			pw.print(false);
			pw.print(5);
			pw.println("name");
			pw.printf("%d",100);
		}
		catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
				
	}
}
