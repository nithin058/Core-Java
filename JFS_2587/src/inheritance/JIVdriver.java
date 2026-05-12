package inheritance;

public class JIVdriver {

	//Hierarchial Inheritance+
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Iare i=new Iare();
		System.out.println(i.i_name);
		System.out.println(i.i_rank);
		System.out.println(i.j_rank);
		System.out.println(i.j_name);
		i.syllabus();
		i.ground();
		System.out.println("********************************");
		
		Vnr v=new Vnr();
		System.out.println(v.j_name);
		System.out.println(v.j_rank);
		System.out.println(v.v_name);
		System.out.println(v.v_rank);
		v.syllabus();
		v.plcements();
		
	}

}
