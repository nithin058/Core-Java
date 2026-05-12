package Thread;

public class Demo {
//which statement when it should execute that is called executiotanal path that is called as THREAD
	public static void main(String[] args) {
	 
		MyThread mt=new MyThread();
		//now this program is a multi threaded program bcoz---the main thread is running and 
		//also the thread we created (mt) is also running so multithreaded.
		mt.start();//---->create a start
		//we should not call directly run method
		//first we should call start method and then the run method
		
		mt.setPriority(Thread.MAX_PRIORITY);//we can set priority of the thread
		mt.setName("My Task");
		for(int i=1;i<=10;i++) {
			System.out.println(Thread.currentThread().getName()+i);
			try {
				mt.sleep(5);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();//got checked exception(InterruptedException) so handled
			}
		}
		
		
		//there is something called priority for threads
		//which threads has max priority that will be executed first
		//even we can set the priorities for thread.
	}
}
