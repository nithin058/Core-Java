package Thread;

//to understand thread lifecycle 
//creates thread and prints its state at each method or 
//each significant points, so that the 6 lifecycle states become visible during one run.

//@author Nithin
//@version 1.0

public class ThreadLifecycle {
	
	//java allows u to create one class inside another class--that is called as an Inner class.
	
	private static class SleepingTask implements Runnable{
		
		@Override
		public void run() {
			// TODO Auto-generated method stub
			System.out.println("Entered RUNNABLE STATE");
			try {
				System.out.println("Going to TIMED WAITING STATE(sleep 2s)");
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("run method over so it goes TERMINATED STATE");
		}
	}
	public static void main(String[] args) throws InterruptedException {
		Thread worker =new Thread(new SleepingTask(),"LifecycleWorker");//new SleepingTask---obj of the sleeping task (ref)
		//or 
		//SleepingTask st=new SleepingTask();
		//Thread t=new Thread(st);
		System.out.println("Thread state:" + worker.getState());
		
		worker.start();//what start method does is it calls the run method of SleepingTask will be called/invoked
		//run() will be invoked/called
		
		Thread.sleep(100);
		System.out.println("Thread state:" + worker.getState());
		
		worker.join();//join method is called when the sleepingtask is completed.
		//like the sleepingtask(another thread we created) when it is terminated.
		//it calls the main method. the main method will be called.
		System.out.println("Thread state:" + worker.getState());
		System.out.println("Lifecycle observation is completed");
	}
	
	

}
