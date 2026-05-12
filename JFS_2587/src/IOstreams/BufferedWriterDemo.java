package IOstreams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

//Advanced version of FileWriter
//it is faster than FileWriter
public class BufferedWriterDemo {
	//Buffer-->Buffer is a temporary memory area used to store data while reading or writing to speed up the
    //reading and writing.

	//instead of one character at a time here all characters are read or written at a time
	public static void main(String[] args) {
		//we cannot directly pass the name of file inside the BufferedWriter directly
		//BufferedWriter takes obj so
		//instead we use FileWriter object ref  and pass to the BufferedWriter Constructor
		try(
				FileWriter fw=new FileWriter("output.txt");
		BufferedWriter bw=new BufferedWriter(fw);//-->passed FileWriter pbj ref in BufferedWriter Constructor
	  ){
			bw.write("helllo codegnan");//to write
			bw.newLine();//for new line
			bw.write("java FullStack");
			bw.flush();
			//writes chunk of data instead of one by one character
			
		} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	}
}
