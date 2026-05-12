package Thread;

public class WaitNotifyDemo {
	public static void main(String[] args) {
		Message message=new Message();
		//this obj is shared by producer constructor and consumer constructor 
		//producer and consumer threads are runnable threads as we implemented runnable
		
	 Producer p=new Producer(message);
	 //sending message obj reference to producer constructor
	 
	 Thread pThread=new Thread(p);
	 //passing the producer reference(which has msg reference also) to the thread constructor
	 
	 //sending message obj reference to Consumer Constructor
	 Consumer c=new Consumer(message);
	 Thread cThread=new Thread(c);
	//passing the Consumer reference(which has msg reference also) to the thread constructor
	  
	 
	 pThread.start();
	 cThread.start();
	 
	 //now we are accessing the message by both threads
	 //consumer and producer so it may cause race condition
	 //lets make the method synchronised to avoid race condition
	 
	}
}
