package pack1;

public class Trianglepatt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=4;i++) {
			for(int j=3;j>=i;j--) {
				System.out.print(" ");
			}
			for(int l=1;l<=i;l++) {
				System.out.print("*");
			}
			System.out.println();
		
		}
		for(int h=1;h<=3;h++) {
			for(int k=1;k<=h;k++) {//1st row=1 star star=no. of the row and print blank spaces
				System.out.print(" ");
			}
			for(int m=3;m>=h;m--) {//we need decrement so m=3;m>=h;m--
				System.out.print("*");
			}
			System.out.println();//   
		}

	}

}
