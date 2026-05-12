package byteStreams;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialiseDemo {
	public static void main(String[] args) {
		try(FileInputStream fis=new FileInputStream("employee.ser");
				BufferedInputStream bis=new BufferedInputStream(fis);
				ObjectInputStream ois=new ObjectInputStream(bis))
		{
			
			Employee e1=(Employee)ois.readObject();
			System.out.println(e1);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//Employee [id=100, name=Rahul, age=22, password=null]
		//password null bcoz we use transient modifier on password 
		//when we want a particular field to skip the serialization process, we 
		  //need to use the modifier 'transient' for that field. 
	}
}
