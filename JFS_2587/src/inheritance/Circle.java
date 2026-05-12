package inheritance;
//Hierarchial Inheritance
public class Circle extends Shape {
	int r=5;
	
	public void areaofCircle (int r) {
		System.out.println("the  of circle is : "+ r);
	    double area=Math.PI*r*r;
		System.out.println("the area of circle is :"+ area);
	}
}

