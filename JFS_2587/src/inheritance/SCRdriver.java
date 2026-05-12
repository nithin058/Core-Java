package inheritance;
//Hierarchial Inheritance

public class SCRdriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r=new Rectangle();
		r.areaofRectangle(8, 9);
		System.out.println(r.b);
		System.out.println(r.side);
		System.out.println(r.l);
		System.out.println(r.Side_2);
		
		Circle c=new Circle();
		c.areaofCircle(7);
		System.out.println(c.r);
		System.out.println(c.side);
		System.out.println(c.Side_2);
		
	}

}
