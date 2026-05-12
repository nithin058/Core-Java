package pack1;

public class Arrayprog3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//find max of array
		int a[]= {9,10,12,4,15};
		int max=a[0]; //assume first and then do comparing
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("max is :"+max);
		
		//min of array
		
		int min=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println(min);
		
	}

}
