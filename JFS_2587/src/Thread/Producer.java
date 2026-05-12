package Thread;
//producer thread
//thread creation so implements runnable
public class Producer implements Runnable{
	private Message message;
	//constructor
	public Producer(Message message) {
		
		this.message=message;
	}
	
	
	public void run() {
		for(int i=0;i<=10;i++) {
			message.write();
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	

}
