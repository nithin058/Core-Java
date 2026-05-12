package pack1;

public class Starpattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//* * * *
		//* * * *
		//* * * *
		//* * * *
//		String[][]a= {{"*","*","*","*"},{"*","*","*","*"},{"*","*","*","*"},{"*","*","*","*"}};
//		for(int i=0;i<a.length;i++) {
//			for(int j=0;j<a[i].length;j++) {// or int j=1;j<=4;j++ bcoz this is not array
//				System.out.print(a[i][j]+ " ");
//			}
//			System.out.println();
//		}
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=4;j++) {// or int j=1;j<=4;j++ bcoz this is not array
//				System.out.print("*"+ " ");
//			}
//			System.out.println();
//		}
//		//*
//		//* *
//		//* * *
//		//* * * *
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=i;j++) {// or int j=1;j<=4;j++ bcoz this is not array
//				System.out.print("*"+" ");
//			}
//			System.out.println();
//		}
		
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			} 
//			System.out.println();
//		}
//		for(int h=1;h<=3;h++) {
//			for(int k=3;k>=h;k--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i-1;j++) {
				System.out.print(" ");
		}
			for(int l=4;l>=i;l--) {
				System.out.print("*");
			}
			System.out.println();
		
	}

}
}
