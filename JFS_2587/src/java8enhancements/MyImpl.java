package java8enhancements;

public class MyImpl {
	public static void main(String[] args) {
		
		Calculator mul=(a,b)-> a*b;
		Calculator add=(i,j)-> i+j;
		Calculator sub=(k,l)-> k-l;
		Calculator div=(c,d)-> c/d;
		
		int diff=sub.operation(10, 6);
		int sum=add.operation(60, 10);
		int Product=mul.operation(7, 2);
		double quotient=div.operation(sum, Product);
		
		System.out.println(Product);
		System.out.println(sum);
		System.out.println(diff);
		System.out.println(quotient);
	}
}
