package pack1;

public class Jaggedarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][]a= {{1,2,3,4},{5,6},{7,8,9,10}};//jagged array
		System.out.println(a.length);
		for(int i=0;i<a.length;i++) {// for rows a.length
			for(int j=0;j<a[i].length;j++) {//a[i].length means the coloumns within that particular row
				System.out.print(a[i][j] +" ");// if we use println o/p comes in one line
			}
			System.out.println();//move to next row
		}
		
		//city names in jagged array
		String[][]b= {{"hyderabad","banglore","mumbai","chennai"},{"vizag","delhi"},{"gurgaon","kolkata","kochi","mysore"}};
		System.out.println(b.length);
		for(int i=0;i<b.length;i++) {// for rows a.length
			for(int j=0;j<b[i].length;j++) {//a[i].length means the coloumns within that particular row
				System.out.print(b[i][j] +" ");// if we use println o/p comes in one line
			}
			System.out.println();//move to next row
		}

	}

}
