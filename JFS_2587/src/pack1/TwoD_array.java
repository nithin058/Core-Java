package pack1;

public class TwoD_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//initialisation and declaration
		int [][]a=new int[3][3];//
		a[0][0]=1;//a0 first row
		a[0][1]=2;
		a[0][2]=3;
		a[1][0]=4;
		a[1][1]=5;
		a[1][2]=6;
		a[2][0]=7;
		a[2][1]=8;
		a[2][2]=9;
		System.out.println(a[2][0]);
		System.out.println(a.length);
		for(int i=0;i<a.length;i++) {// for rows a.length
			for(int j=0;j<a[i].length;j++) {//a[i].length means the coloumns within that particular row
				System.out.print(a[i][j] +" ");// if we use println o/p comes in one line
			}
			System.out.println();//move to next row
		}
		//store food items in matrix
		String[][]b= {{"dosa","idli","vada"},{"poha","upma","dal"},{"semiya","puri","bajji"}};
		//we can write matrix simply in this way
		System.out.println(b.length);
		for(int i=0;i<b.length;i++) {// for rows a.length
			for(int j=0;j<b[i].length;j++) {//a[i].length means the coloumns within that particular row
				System.out.print(b[i][j] +" ");// if we use println o/p comes in one line
			}
			System.out.println();//move to next row
		}
		
		//store 16 students marks in matrix
		int [][]c= {{20,18,17,19},{15,16,18,14},{20,16,10,12},{13,16,20,13}};
		System.out.println(c.length);
		for(int i=0;i<c.length;i++) {// for rows a.length
			for(int j=0;j<c[i].length;j++) {//a[i].length means the coloumns within that particular row
				System.out.print(c[i][j] +" ");// if we use println o/p comes in one line
			}
			System.out.println();//move to next row
		}
	}

}
