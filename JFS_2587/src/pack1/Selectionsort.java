package pack1;

public class Selectionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a= {22,13,7,39,5,10,11};
		int temp;
		for(int i=0;i<a.length;i++) {
			int min=i;//assuming min as 1st value
			for(int j=i+1;j<a.length;j++) {
				//condition to find min(if)
				if(a[j]<a[min]) {
					min=j;
				}
			}
			temp=a[i];//holding first value and a[i] becomes empty
			a[i]=a[min];//giving min value to first (i=0) and a[min] empty
			a[min]=temp;//the j value in min gets swapped like if j=3 the temp goes to a[3]
		}	
		
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+ " ");//print sorted array
			
		}	
			
		}
		
	}


