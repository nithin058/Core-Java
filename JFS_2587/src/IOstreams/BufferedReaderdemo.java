package IOstreams;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//reads a chunks of data at a time instead of character by character
public class BufferedReaderdemo {
	public static void main(String[] args) {
		
		try(
				FileReader fr=new FileReader("output.txt");
				BufferedReader br=new BufferedReader(fr);
		){
			String line;
			
			while((line=br.readLine())!=null) {//for String null
				//for integer -1
				System.out.println(line);
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
