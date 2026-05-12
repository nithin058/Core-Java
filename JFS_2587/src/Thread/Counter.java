package Thread;

public class Counter {
	//creating variable count
	private int count=0;
	
	//creating method increment to increase value of count
	
	public synchronized void increment() {
		//giving synchronised keyword so that threads dont race and run one after another
		count++;
	}
	
	//to get the count 
	public int getCount() {
		return count;
	}

}
