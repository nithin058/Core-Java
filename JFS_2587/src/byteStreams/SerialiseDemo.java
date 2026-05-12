package byteStreams;

import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerialiseDemo {
	public static void main(String[] args) {
		
		//create Object for Employee class and we should Serialise it
		Employee e=new Employee(100, "Rahul", 22,"Nithin@22");
		//Step 1: Created Object
		//Step 2 : Serialisation
		//how Serialisation:
			//Create FileOutputStream(fos) Object
			//pass the fos object to BufferedOutputStream(bos)
		    //Pass the bos to ObjectOutputStream constructor
		
		//instead of calling close everytime we use try instead
		
		//Create FileOutputStream(fos) Object
		try(FileOutputStream fos=new FileOutputStream("Employee.ser");//for Serialised files we use .ser extension
				//pass the fos object to BufferedOutputStream(bos)
				BufferedOutputStream bos=new BufferedOutputStream(fos);
				
				//Pass the bos to ObjectOutputStream constructor
				ObjectOutputStream oos=new ObjectOutputStream(bos))
				{
				//writeObject does the Serialisation
					oos.writeObject(e);
					System.out.println("Serialisation is complete");
				}catch (FileNotFoundException e1) {
					// TODO: handle exception
					e1.printStackTrace();
				}catch(IOException e2) {
					e2.printStackTrace();
				}
		
		//we get java.io.NotSerializableException
		
		//to avoid we should make the class(which object we converting to byteStreams)
		//should implement interface Serialisable
		//ex:  public class Employee implements Serializable 
				
				
	}
}
