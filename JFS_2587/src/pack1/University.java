package pack1;

public class University {
	
	//Create a class by name University
	//write 4 variables
	//create 2 constructors 2 methods.
	//print variables and call costrct. and method
	String name;
	String place;
	int rank;
	int blocks;
	
	public University(String name,String place,int rank,int blocks) {
		System.out.println("from a constructor");
		this.blocks=blocks;
		this.name=name;
		this.place=place;
		this.rank=rank;
		System.out.println("************************");
	}
	
	public String sports(String games) {
		return games;
	}
	
	public static void blocks() {
		System.out.println(4);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		University u=new University("IARE","dundigal",11,3);
		System.out.println(u.blocks);
		System.out.println(u.name);
		System.out.println(u.place);
		System.out.println(u.rank);
		System.out.println("************************");
		
		University u1=new University("VNR","Bachupally",3,6);
		System.out.println(u1.blocks);
		System.out.println(u1.name);
		System.out.println(u1.place);
		System.out.println(u1.rank);
		System.out.println("************************");
		
		System.out.println(u.sports("Cricket"));
		System.out.println("************************");
		blocks();
		System.out.println("************************");

	}

}
