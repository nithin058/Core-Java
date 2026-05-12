package pack1;
import java.util.Scanner;

public class Starleft {
	//* * * *
	//  * * *//hw
	//    * *
	//      *

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//mirror image of rightangled triangle
		for(int i=1;i<=4;i++) {
			for(int j=3;j>=i;j--) {
			System.out.print(" ");
		}
			for(int h=1;h<=i;h++) {
				System.out.print("*");
			}
			for(int m=2;m<=i;m++) {
				System.out.print("*");
			}
			System.out.println();
	}
		for(int l=1;l<=4;l++) {
			for(int n=1;n<=l;n++) {
				System.out.print(" ");
			}
			for(int o=3;o>=l;o--) {
				System.out.print("*");
			}
			for(int p=2;p>=l;p--) {
				System.out.print("*");//* *( for 2 i took 2
									 //*
			}
			System.out.println();
		}
		
		  //****  - homework
		  //*  *
		  //*  *
		  //****
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		System.out.println();
		
		for(int i=1;i<=n;i++) {//rows create
			for(int j=1;j<=n;j++) {//coloumns create 
				if(i==1||i==n||j==1||j==n) {// or condition
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();

} 
}
}

