package com.cdg.pack1;

import java.io.FileInputStream;//imported it
import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckedExceptiondemo {
	public static void dosome() throws FileNotFoundException {//EXCEPTION PROPOGATION--PASSING EXCEPTION(PROPOGATING EXCEPTION BY USING THROWS KEYWORD
		readfile();//---->has exception
	}
	//when we work with files we get these exceptions(Checkedexceptions).
	//when u want to read a file or use a file we use a class called
	public static void readfile() throws FileNotFoundException{//i made it static so that i dont need to call the obj
		FileInputStream fis=new FileInputStream("abc.txt");//the exception here is not handled instead the exception passed to the caller of the class
		//name of the file which we want to read is passed into the constructor
		//i am getting exception: Unhandled exception type FileNotFoundException
		//FileNotFoundException is part(type) of IOException
	}
	//throws do not handle exception

	public static void main(String[] args){//u can either add throws declaration or handle exception(try and catch block)
		// TODO Auto-generated method stub
		//we can handle this exception with try catch block 
		//or use throws declaration
		
		//compiler gave error when we wrote the fileinputstream---->so checked exception
		
		//files,databases,sockets are resources.
		//when u work with resources the Checked Exceptions are thrown
		
		//throws just says that  the method has exception in it.
		//and forwards the responsibility of Exception handling to the caller of the method.
		
		try{dosome();//caller of the method
		}catch(FileNotFoundException f){
			 System.out.println("could not locate the specified file");//i am getting error when i called the method which has Filenot found exception
		}
		//this means if  we use throws the exception is not handled.
		//whenever the CheckedException it should be handled we cant skip it . we shouldhandle it
		//using try catch block
	}

}
