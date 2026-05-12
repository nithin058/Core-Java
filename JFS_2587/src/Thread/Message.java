package Thread;
//why we create msg class
//producer creates a obj using msg obj

public class Message {

private boolean isMessageAvailable=false;
	//consumer thread use read method to read msg
	public synchronized void read() {
		try {
		while(!isMessageAvailable) {
				wait();//waits untill producer writes the message
				
				System.out.println("read the message");
				//after reading msg ,update boolean variable
				isMessageAvailable=false;
				notifyAll();
				//notifyAll method says to producer that the msg produced
				//is consumed now create other msg
			}
		
		}
			catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}//wait method will release the lock
			//for other method which is waiting
			//this is bcoz if producer created the msg the consumer should read it
			//so we kept wait() is message available=true 
			//the producer created msg and wait will apply
			//now lock released and consumer thread will read msg
			
		}
	
	//producer thread use this write() method to produce or write msg
	public synchronized void write() {
		try {
			while(isMessageAvailable) {
				wait();
			}
			System.out.println("Writing the message");
			isMessageAvailable=true;
			notifyAll();
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		//wait(), notify(), notifyAll() these should be written in only synchronised block 
		//otherwise it give IllegalMoniterStateException
		
	}
}
