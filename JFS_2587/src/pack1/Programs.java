package pack1;

public class Programs {

	public static void main(String[] args) {
		//Strong number
		//sumof factorial of digits=original number
		int n=145;
		int temp=n;
		int sum=0;
		while(n>0) {
			int rem=n%10;
			int fact=1;
			for(int i=1;i<=rem;i++) {//we need factorials for each number so
				fact=fact*i;//finding factorial
			}//calc fact fully first then outside loop add the fact
			sum=sum+fact;//adding factorials
			n=n/10;//repeat untill 0
			
		}
		System.out.println(sum);
		if(sum==temp) {
			System.out.println("Strong number");
		}
		else {
			System.out.println("not a Strong number");
		}
		


	
	
	
	}
	



}
		// TODO Auto-generated method stub
		
//		int num = 655678;
//		int rev =0;
//		while(num>0) {
//			int rem=num%10;// gives last digit
//			rev=rev*10+rem;//shifts the left and adds the new digit
//			num=num/10;
//			
//		}
//		System.out.println(rev);
		 
	//PALINDROME
		
//		int num = 6556;
//		int temp=num;//stores the original otherwise at the end the number becomes 0
//		int rev =0;
//		while(num>0) {
//			int rem=num%10;// gives last digit
//			rev=rev*10+rem;//shifts the left and adds the new digit
//			num=num/10;
//			
//		}
//		System.out.println(rev);
//		if(rev==temp) {
//			System.out.println("PALINDROME");
//		}
//		else {
//			System.out.println("not PALINDROME");
//		}
//		//SPY Number

//		int num=12345;
//		int sum=0;
//		int product=1;
//		while(num>0) {
//			int rem=num%10;
//			sum =sum+rem;//0+5+4+3 adds the digits
//			product=product*rem;//multiplies all digits
//			num=num/10;
//			
//		}
//		System.out.println(sum);
//		System.out.println(product);
//		if(sum==product) {
//			System.out.println("Spy number");//sum and product should be same
//		}
//		else {
//			System.out.println("not a Spy number");
//		}
		



