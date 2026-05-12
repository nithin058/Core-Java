package pack1;

public class Bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a= {12,3,20,15,99,13};
		int n=a.length;
		int temp;
		for(int i=0;i<n;i++) {// to make rounds
			for(int j=0;j<n-1-i;j++) {//here i kept i because it will not compares the highest which is already sorted at last
				if(a[j]>a[j+1]) {//if 12>3
					temp=a[j];// temp holds value like a[0]
					a[j]=a[j+1];//assigning a[0] to a[1]
					a[j+1]=temp;//a[1]will become temp(holding value of a[0]
					
				}
			}
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");// to print sorted array
		}
	}

}
