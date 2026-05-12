package Encapsulation;

public class Series {
	//Binding of variables and methods in a single entity-encapsulation(ex:class)

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1,2,5,10,17
		int n=5;
		for(int i=0;i<n;i++) {
			int value=i*i+1;
			System.out.print(value+ " ");
		}
		System.out.println();
		//1,2,9,28,65																					
		for(int i=0;i<n;i++) {
			int value1=i*i*i+1;
			System.out.print(value1+ " ");
		}
	}

}
