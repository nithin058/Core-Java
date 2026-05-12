package com.cdg.pack1;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=10;
		int j=0;
		try{
		int z=i/j;
		System.out.println(z);
		}catch(Exception e) {
			e.printStackTrace();//it prints the details related to the exception
		}
		System.out.println("exiting the program...");//this is printed even we have exception
		//this is how exception handling happens.
		try {
		String[] fruits =new String[3];//length-0,1,2
		fruits[0]="apple";
		fruits[1]="mango";
		fruits[2]="kiwi";
		fruits[3]="guava";//whereas i wrote fruits[3] which is more than array length but compiler not showed error but only gave exception when we execute it
		//so thats why it is unchecked exception
		//ArrayIndexOutOfBoundsException:
		//ArrayIndexOutOfBoundsException: when we try to insert more elements into an array than the specified size
		//here length is 0,1,2 but we gave more than the length so arrayindexoutofbounds exception.
		}catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("exited");//statements after the try catch block
//Exception in thread---(for a program a thread is created in java and it uses that thread to run our program)
		//thread is line of execution.
		//if we divide a num with 0 in java 
		//it throws exception in--"main" java.lang.ArithmeticException: / by zero
		//at JFS_2587/com.cdg.pack1.Demo.main(Demo.java:9)9---exception in which line
		//some abnormal situation or abnormality---Exception
		//when we get exception we should handle those exceptions( bcoz of that one abnormality or exception
		//whole program is not running 
		//so we should handle the exception. this is exception handling.
		//EXCEPTION HANDLING:the Mechanism of handling an Exception.
		//Exception--abnormal termination.//some type of errors that we can handle
		
		//risky lines of code or which line may get exception that is try{} block 
		//and try will give exception to another block called catch(){} block.
		
		//once we catch exception the remaining program can have graceful termination(termination)

	}

}
