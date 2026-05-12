package streams;

public class MethodReferenceDemo {
	
	
	public String stringconcat(String c,String d) {
		return c+d;
	}
	
	public static String concatname(String e,String f) {
		return e+f;
	}
	public static void main(String[] args) {
		//Lamda Expression
		Methodref cr=(a,b)->a+b;
		
		MethodReferenceDemo crd=new MethodReferenceDemo();
		//Instance Method reference
		Methodref cr1=crd :: stringconcat;
		
		//static method reference
		Methodref cr2=MethodReferenceDemo::concatname;
		
		System.out.println(cr1.namegenerator("nithin", "sai"));
		System.out.println(cr2.namegenerator("anup", "kumar"));
}
}
