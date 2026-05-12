package Collectionframework;

public class Wrapperdemo {
	
	//how to create primitive datatypes to primitive obj
 public static void main(String[] args) {
	 
	 int primitivedatatype=10;
	 
	 //int primitive to Obj
	 Integer intObj=Integer.valueOf(primitivedatatype);
	
	 
	 //Object to primitive type conversion
	 int intVar=intObj.intValue();
	 //use a method in integer class and converting primitive to obj
	 //method to convert primitive type to Object
	 //and method to convert object to Primitive
	 //this is called as Manual Conversion
	 
	 //primitive int
	 int n=20;
	 Integer intObjvar=n;//--->AUTOBOXING
	 //we got new feature in java called AUTOBOXING OR AUTOMATIC CONVERSION
	 //if we primitive datatype to obj dirctly or automatically
	 //this is done by 
	 //Integer objref=variable name we gave;
	 //--->AUTOBOXING
	 
	 
	 //AUTOUNBOXING
	 int var=intObjvar;
	 //int variable name=obj reference; we gave
	 
}
}
