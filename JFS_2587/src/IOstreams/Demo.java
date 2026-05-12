package IOstreams;
import java.io.File;
import java.io.IOException;
public class Demo {
	
	public static void main(String[] args) throws IOException {
		
		//create a directory 
		//create 4 text files in that directory
		//list out names of all the files in directory
		
		File dir=new File("mynotes");
		//create a directory
		
		if(!dir.exists()) {//if dir not exists create one
			if(dir.mkdir()) {//if directory created
				System.out.println("directory created:"+ dir.getAbsolutePath());
				//getAbsolutePath()-->to get full address of file..etc
			}
			else {
				System.out.println("Unsuccesful");
			}
		}else {
			System.out.println("dir exists:"+dir.getAbsolutePath());
		}
		
		//to create a text file inside directory 
		//u have to pass directory ref and file name both in the file object
		File file1=new File(dir,"filetext1");//it means the file1 will be created inside dir
		File file2=new File(dir,"filetext2");
		File file3=new File(dir,"filetext3");
		File file4=new File(dir,"filetext4");
		//this creates a objects only 
		//actual files are not created yet
		
		//to create actual files
		System.out.println("filetext created:"+file1.createNewFile());
		System.out.println("filetext created:"+file2.createNewFile());
		System.out.println("filetext created:"+file3.createNewFile());//IOException comes use Throws 
		System.out.println("filetext created:"+file4.createNewFile());
		
		//now to list out the names of filetexts 
		String[] filename=dir.list();//list() will list out the filetexts into arrays of Strings or String Arrays
		
		if(filename==null||filename.length==0) {//to avoid NullPointerException
			//why this condition
			//if there is no values and if we get null
			//then we will get NullPointerException
			System.out.println("Directory is Empty");
		}//to avoid NullPointerException
		else {
			System.out.println("Contents of the Directory:");
			for(String f:filename) {//Enhanced For loop
				System.out.println(f);//to print filenames
			}
		}
		
		
	}
}
