package Maps;

public class Course1 {
	int courseid;
	String coursename;
	double coursesalary;
	
	public Course1(int courseid,String coursename,double coursesalary) {
		this.courseid=courseid;
		this.coursename=coursename;
		this.coursesalary=coursesalary;
	}
	
	public String toString(){
		return"[courseid:"+courseid+",coursename:"+coursename+",coursesalary:"+coursesalary+"]";
	}
}
