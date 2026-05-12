package pack1;

public class Arrayprog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1.Declaration
//		int []a;
//		//instantiation
//		a=new int[5];
		
	//declaration and instantiation in one line (type and size of train)
		int []a=new int[5];
		
		//initialisation
		a[0]=5;
		a[1]=2;
		a[2]=10;
		a[3]=6;
		a[4]=19;
		System.out.println(a[2]);
		System.out.println(a[3]);
		System.out.println(a.length);
		
		//iteration (fetching all at once)
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
			
		//store food item name into array
		String b[]=new String[3];
		b[0]="sambar";
		b[1]="idli";
		b[2]="biryani";
		System.out.println(b[1]);
		System.out.println(b.length);
		
		for(int j=0;j<b.length;j++) {
			System.out.println(b[j]);
		}
		}
	}

}
