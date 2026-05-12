package IOstreams;
//Character Stream Class

//FileReader-->reads--> INPUTSTREAM
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
public class FileReaderDemo {
	public static void main(String[] args) {
		try(FileReader fr=new FileReader("pledge.text")){
			int character;
			System.out.println("reading the file");
			//read() method reads one char at a time
			//it returns -1 if the char are not there to read
			//read() reads character and return the ASCii value of that letter
			//thats why we give int character.
			
			while((character=fr.read())!=-1) {//character =fr.read() one character at a time !=-1(till no elements left to read)
				//gives the ascii value they will be printed
				//System.out.println(character);//this gives ASCII values of those characters
				//to get only characters and  not ASCII values
				System.out.print((char)character);//use char in() -->typecasting
			}
		} 
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
