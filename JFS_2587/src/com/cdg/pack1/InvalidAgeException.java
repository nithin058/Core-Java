package com.cdg.pack1;

public class InvalidAgeException extends Exception{
	//first create the customexception class name
	//extend the exception class with customexception class
	//u can either extend runtime or checked exception ur wish
	InvalidAgeException(String message){//the string becoz we should print this message if exception occurs
		super(message);//created constructor and used super keyword (this calls throwable class as exception is a part of throwable)
		//throwable has some methods which helps in printing this method
		//super calls parent class constructor(exception)
	}

}
