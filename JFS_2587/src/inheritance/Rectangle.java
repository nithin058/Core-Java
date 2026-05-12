package inheritance;
//Hierarchial Inheritance
public class Rectangle extends Shape {
	int l=10;
	int b=20;
	public void areaofRectangle(int l,int b) {
		int ar=l*b;
		System.out.println("the area of rectangle : "+ ar);
	}
}
