package Thread;

public class TestMyTask {

	
	public static void main(String[] args) {
		MyTask m=new MyTask();
		//created an obj of MyTask(it extended runnable interface)
		//runnable thread will be created.
		
		//pass this reference to thread class constructor
		Thread t=new Thread(m);//---passing the runnable thread object reference to the thread object
		t.start();
	
	
	
	}
}
