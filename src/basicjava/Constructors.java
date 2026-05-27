package basicjava;

import java.lang.invoke.ConstantCallSite;

public class Constructors {
	int studId;
	String studName;
	
	public Constructors(int studId, String studName){
		this.studId=studId;
		this.studName=studName;
		
	}
	public void printdtls() {
		System.out.println("Student ID : "+studId);
		System.out.println("Student Name : "+studName);
	}
	
	public static void main(String[] args) {
		
		Constructors stud1=new Constructors(101, "gold");
		stud1.printdtls();
		Constructors stud2=new Constructors(102,"silver");
		stud2.printdtls();
	}

}
