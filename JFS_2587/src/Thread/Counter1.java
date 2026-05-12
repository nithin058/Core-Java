package Thread;

public class Counter1 {

	
	public static void main(String[] args) {
		//lamda Expresion
		Counter c=new Counter();
		Thread t1=new Thread(()->{//()--run method
		//run method implementation
			for(int i=0;i<1000;i++) {
				c.increment();
			}
		});
		//lets do another thread
		Thread t2=new Thread(()->{
			for(int i=0;i<1000;i++) {
				c.increment();
			}
		});
		
		t1.start();//we get output only 0
		//but acc to code output should be 1000
		//and this task to increase should be done by
		//Thread t1
		//main thread which is there in program(by default)
		//we use t1.join()---bcoz the main thread is running always
		//in background so to stop main thread and let the t1 thread run
		//we use t1.join() method
		//after completing t1 thread execution. Main thread will again execute after that
		t2.start();
		try {
			t1.join();
			t2.join();//---for t2 also we need the main thread to stop and 
			//execute the t2 thread so t2.join()
			//but the output will be 1726 or 1509 or diff values but we should need 2000
			//that means thread t1 and thread t2 both are competing for this 
			//if t1 execute upto some no. and t2 is performing execution
			//to prevent this and let the one thread perform fully and then move to next thread we use
			//SYNCHRONISATION.
			//go to the method and give SYNCHRONISED kEYWORD.
			//now first thread complete its task and then second thread will run
			//it will lock till the first thread is ran fully and 
			//then it releases its lock and lets other thread run
			//this is SYNCHRONISATION.//now we get output 2000
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//we get interrupted exception so handle with try catch
		System.out.println(c.getCount());//now ew wwill get 1000 as output
	}
}
