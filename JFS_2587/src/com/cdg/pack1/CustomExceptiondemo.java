package com.cdg.pack1;



public class CustomExceptiondemo {
	
	public static void checkAge(int age) throws InvalidAgeException{//as we throwed an exception we should pass or handle it 
		// to pass use throws
		if(age<18) {
			//throw an exception.......InvalidAgeException(user defined exception)
			//using throw to throw an exception here
			//new InvalidAgeException----object for InvalidAgeException
			throw new InvalidAgeException("invalid age is passe, please check ur age");//---here msg is given as it is calling constructor which we gave string as parameter
		//InvalidAgeException a=new InvalidAgeException("invalid age is passe, please check ur age");---obj for previous(InvalidAgeException) class 
		}else {
			System.out.println("eligible");
		}
		
	}
	public static void main(String[] args) {
		try {
		checkAge(15);}//exception is given now
		catch(InvalidAgeException a) {
			System.out.println("throws exception");
		}
	}
 //Finally block---cleanup operations.
	//any code in the finally even with exception will guranteely run --thats why cleanup activities.
}
