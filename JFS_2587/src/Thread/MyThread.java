package Thread;

/*Creation of thread
 * by extending Thread class
 */

public class MyThread extends Thread {

	public void run() {//overriding run method of thread class
		System.out.println(Thread.currentThread().getName());
		for(int i=1;i<=10;i++) {
			System.out.println("from MyThread" +i);
			//CPU chooses when the thread should run.
			//even if u give max priority --then also we cant say that it will be executed first
			
			//to pause the thread for sometime ----there is a method called Sleep.
			//to not causing immediate running of thread we r giving  pause for thread for sometime.
			//pauses the thread for 500 milliseconds.
			
			//when we use sleep we get exception(Interrupted Exception) so use exception handling(try catch)
			//Interrupted Exception----Checked Exception
		}
		
	}
	
	
}
