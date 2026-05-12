package Assignments;
import java.util.Scanner;
public class MajorityElement {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int b=s.nextInt();
		int[] a=new int[b];
		
		for(int k=0;k<b;k++) {
		 a[k]=s.nextInt();
		}
		for(int i=0;i<b;i++) {
			int count=0;
			for(int j=0;j<b;j++) {
			if(a[i]==a[j]) {
				count++;
			}
			}
			if(count>b/2) {
				System.out.println(a[i]);
				return;
			}
			else {}
		}
		System.out.println(-1);
	}
}
