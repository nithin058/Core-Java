package Assignments;

public class Firstandlast {

	public static void main(String[] args) {
		
		int []a= {1,2,2,2,2,3,4};
		int target=2;
		int first=-1;
		int last=-1;
		
		for(int i=0;i<a.length;i++) {
			if(a[i]==target) {
				if(first==-1) {
				first=i;//only need first occurence so 
				}
				last=i;///keep updating only if first ==target
			}
			
		}
		System.out.println(first);
		System.out.println(last);
	}
}
