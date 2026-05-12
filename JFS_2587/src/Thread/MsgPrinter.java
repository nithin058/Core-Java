package Thread;

public class MsgPrinter implements Runnable {//implementing runnable interface

	public void run(){//overriding run method of runnable
		for(int i=1;i<=5;i++) {//printing 5 times
		System.out.println("Learning Java Threads");
		}
	}
	
	public static void main(String[] args) {
		MsgPrinter mp=new MsgPrinter();//creating obj for runnable thread class
		
		
		Thread t=new Thread(mp);//passing the object of the runnable thread to Thread class Constructor
		try {
		t.sleep(1000);//if we use sleep we got exception and handled using try catch block
		}catch(InterruptedException e){
			e.printStackTrace();//prints where and which line an =d what exception occured
		}
		t.start();//to access the run method of a Thread we have to use start()--it internally runs run method also
	}
}
