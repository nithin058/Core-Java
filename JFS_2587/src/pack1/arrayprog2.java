package pack1;

public class arrayprog2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,3,5,6,7};
		int sum=0;//we can directly give like this
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];//adding till i<a
			System.out.println(a[i]);
		}
		System.out.println(sum);
		//write a prog to print sum of all elements of array
		System.out.println(a[0]+a[1]+a[2]+a[3]+a[4]);
		
		
		
		
	}

}
