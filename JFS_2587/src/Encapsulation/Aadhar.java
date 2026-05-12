package Encapsulation;

public class Aadhar {
	//Design class by name
	//AAdhar card with:
	//adhar number
	//name //make sure all properties are private
	//use getter and setter method to assign and fetch value
	
	private String name;
	private long adhar_num;
	public String getName() {
		return name;//get returns name
	}
	public void setName(String name) {
		this.name = name;
	}//set doesn't return
	public long getAdhar_num() {
		return adhar_num;
	}
	public void setAdhar_num(long adhar_num) {
		this.adhar_num = adhar_num;
	}
	
}
