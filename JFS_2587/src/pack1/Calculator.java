package pack1;

public class Calculator {
	String name="Raju";//global variable
	public int add(int a,int b) {//it gives wrong if only i keep int instead of void becos it is return type
		int c=a+b;
		return c;//so we should return the int(which is output datatype) if we dont use void
	}
	public double div(double a,double b) {
		double d=a/b;
		return d;
	}
	public int mul(int a,int b) {
		return a*b;
	}
	public int mod(int a,int b) {
		return a%b;
	}
	public String getName(String name)//local variable {
		System.out.println(this.name);//to access global variable use this in sysout
		return name;//directly we can return without giving datatype
	}
	public String getBranch(String branch) {
		return branch;
	}
	public long getMob(long num) {
		return num;
	}
	//inside method-local variable ,outside of method -global variable
	public double getSalary(double salary) {
		return salary;
	}
	//we can't give one method inside another method so we can't create method in main method
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//use of parametrised method
		Calculator c=new Calculator();
		System.out.println(c.add(5, 6)); //giving parameters as it is parametrised method
		//if i give system.out.println inside method we dont need return and we should give void as return type so i printed here
		System.out.println(c.div(12.0,2.0 ));
		System.out.println(c.mul(4, 5));
		System.out.println(c.mod(47, 7));
		System.out.println(c.getName("Nithin"));//local variable(nithin) does not affect global variable raju
		System.out.println(c.getBranch("CSE"));
		System.out.println(c.getMob(6304417580l));
		System.out.println(c.getSalary(50000));
	}

}
