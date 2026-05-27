package basicjava;

public class ObjectClass {
	
	int studId;
	String studName;
	String studDegree;
	
	public void PrintDetails() {
		System.out.println(studId);
		System.out.println(studName);
		System.out.println(studDegree);

	}

	public static void main(String[] args) {
		ObjectClass stud1=new ObjectClass();
		stud1.studId=101;
		stud1.studName="gildon";
		stud1.studDegree="bsc";
		stud1.PrintDetails();
		ObjectClass stud2=new ObjectClass();
		stud2.studId=102;
		stud2.studName="brian";
		stud2.studDegree="mca";
		stud2.PrintDetails();
		
	}

}
