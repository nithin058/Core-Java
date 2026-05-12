package Assignments;

public class EquillibriumIndex {
	 public static void main(String[] args) {
		int[] a= {1,3,5,2,2};
		int totalsum=0;
		for(int i=0;i<a.length;i++) {
			totalsum+=a[i];
		}
		int leftsum=0;
		for(int j=0;j<a.length;j++) {
			totalsum-=a[j];
			if(totalsum==leftsum) {
				System.out.println(j);
				return;
			}
			leftsum+=a[j];
			
		}
		System.out.println(-1);
		
	}
}
