package IOstreams;

//Character Stream Class
//FileWriter--->writing -->OutputStream
import java.io.FileWriter;
import java.io.IOException;

//create filewriter
//enter text in it
public class FileWriterDemo {
	public static void main(String[] args) {
		
		try {
			//FileWriter fw=new FileWriter("pledge.text");
			FileWriter fw=new FileWriter("pledge.text",false);//here in this constructor one argument is passed that is String(name of file)
			//pass file name in Constructor of FileWriter
			//we get IOException we should handle it
			
			//we can create FileWriter objects in diff ways:
			//there are overloaded Constructors 
			//another constructor takes string and boolean as arguments
			
			fw.write("India is my own country");
			//write() method writes the data but its still in the stream
			//to get Flushed out(means get data out of Stream) we use Flush() method
			//to get new line use NEWLINE character
			fw.write("\n");
			fw.write("India is famous for its ethnicity");
			fw.write("\n");//to go to next line
			//we can write array also
			char[] ch= {'H','E','L','L','O'};
			fw.write(ch);//write() we can also write arrays
			fw.write("\n");
			
			fw.flush();
			//fw.close(); or use try with resources block
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//in old we have to use close() method once we complete the block 
		//here if we use try with resources block then we need not use close() method
		
		//In try with resources block which classes are eligible
		//only the classes that are Implementing the AutoClosable Interface(Closable implements AutoClosable)
		
		
		//FileWriter fw=new FileWriter("pledge.text",true);-->true means it just adds/appends the text/data to the existing data/text which is there already
	}
}
