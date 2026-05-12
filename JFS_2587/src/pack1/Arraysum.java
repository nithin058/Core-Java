package pack1;

public class Arraysum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//wap sum of elements in an array
//		int []a= {9,4,6,2,8};
//		int sum=0;
//		for(int i=0;i<a.length;i++) {//iterating the elements
//			sum+=a[i];//sum of a[0] next goes out prints sum and new sum gets added to a[1] and it repeats untill a.length-1
//			
//			
//		
//		}
//		System.out.println(sum);
//		double average=(double)sum/a.length;//explicit typecasting or we get 5 as output but i need as decimals
//		System.out.println(average);
//		//wap to reverse a given array
//		//{9,1,6,7,5,6}
//		int []b= {9,1,6,7,5,6};
//		
//		for(int i=b.length-1;i>=0;i--) {
//			System.out.print(b[i]+" ");//it prints in reverse just max to min no. of array it prints in reverse
//		}
//		
//		
//		//wap largest number
//		//smallest number
//		int []c= {12,29,6,31,2,9};
//		int min=c[0];
//		int max=c[0];
//		for(int i=1;i<c.length;i++) {
//			if(c[i]<min) {
//				min=c[i];	
//			}
//		}
//		for(int i=1;i<c.length;i++) {
//			if(c[i]>max) {
//				max=c[i];
//			}
//		}
//		System.out.println(max);
//		System.out.print(min);//after running all highests and lowests it prints at last the highest so system.out.println is out of loop
//			
		//wap to fing how many even and odd numbers are there in array
//		int []d= {12,29,6,31,2,9};
//		int even_count=0;
//		int odd_count=0;//count
//		for(int i=0;i<d.length;i++) {
//			if(d[i]%2==0) {
//				even_count++;//increase count if more even are there
//			}
//			else {
//				odd_count++;//++ is to increase the count if more odd are there
//			}
//		}
//		System.out.println(odd_count);
//		System.out.println(even_count);
		
		//wap to print duplicate elements in given array
		//{12,29,6,31,2,9,6,5,31}
		int []a={12,29,6,31,2,9,6,5,31};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {//we should see next one to compare whether duplicate or not
				if(a[i]==a[j]) {
					System.out.println(a[i]);
				}
			}
		}
	}

}
