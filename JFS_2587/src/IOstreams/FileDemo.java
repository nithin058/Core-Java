package IOstreams;

import java.io.File;
import java.io.IOException;

//How to create a new file using java program /using FileDemo class
public class FileDemo {
	
	public static void main(String[] args) throws IOException{
		//Create a File Object
		//In File object Constructor u should name the file("jfs2587.txt")
		File file=new File("jfs48.txt");
		//this creates a object only 
		//actual file is not created yet
		
		//to check whether file created or not we use file.exists()
		System.out.println("before createNewFile() method:"+ file.exists());//if true exists
		//if false not created or not exists
		System.out.println("***************************************************");
		//to create file we should use createNewFile()--method
		file.createNewFile();
		//it gives IOException handle it or use throws
		System.out.println("after createNewFile() method:"+file.exists());
		
		//we can also create a Directory here not only a file
		//create obj and give name of directory in constructor 
		File dir=new File("My Directory");
		dir.mkdir();
		//mkdir()--makedirectory method---creates a folder(Directory)
		//directory is a folder
		
		System.out.println(file.isFile());//isFile()--checks whether it is file or not
		System.out.println(dir.isDirectory());//isDirectory()--checks whether it is Directory or not
		//to see ur directory and file 
		//click on folder and refresh u will get to see ur directory and files
	}
}
