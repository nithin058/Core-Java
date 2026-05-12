package strings;

public class WrapperClassesDemo {
	public static void main(String[] args) {
		int a=5;
		Integer intObj=Integer.valueOf(a);//Primitive to Object
		
		//Obj to primitive
		int intVar=intObj.intValue();
		
		//AutoBoxing
		int b=6;
		int intObj1=b;
		
		//Auto-Unboxing
		int intvar=intObj1;
		
	}
}
