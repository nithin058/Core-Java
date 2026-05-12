package Maps;

public class Course implements Comparable<Course> {
	int cid;
	String cname;
	double csalary;
	
	public Course(int cid,String cname,double csalary) {
		this.cid=cid;
		this.cname=cname;
		this.csalary=csalary;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "[courseid:"+cid+",coursename:"+cname+",coursesalary:"+csalary+"]";
	}
	
	public int compareTo(Course c) {
		return Integer.compare(this.cid, c.cid);
	}
	

	}

