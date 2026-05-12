package Thread;

public class Innerclass {
	//how to write inner class
	//other way of creating thread using inner class
	public static void main(String[] args) {
		//passing anonymous class in thread constructor
		//writing all the method implementation 
		//inside the thread class constructor
		//thread t=new Thread(new class(){
		//method implementation
		//});
		Thread t=new Thread(new Runnable(){//anonymous class
				//method implementation
				public void run() {
			for (int i=0;i<=5;i++) {
				System.out.println(i);
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}		
		}		
	);//thread constructor
		//one way of creating thread
		//one class (runnable{} is inside another class
		//so INNER CLASS
	}

}
