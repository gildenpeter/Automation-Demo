package basicjava;
class Member{
		String name;
		int age;
		long phoneno;
		String address;
		double salary;
		
 public void printdtls() {
	System.out.println("Name : " +name);
	System.out.println("Age : "+age);
	System.out.println("Phone Number : "+phoneno);
	System.out.println("Salary ; "+salary);
 }
	
}
class Employee extends Member{
	String spec;
}
class Manager extends Member{
	String dept;
}
public class MemberHier {

	public static void main(String[] args) {
		Manager ob= new Manager();
		ob.name="Brian";
		ob.age=24;
		ob.address="vypin";
		ob.phoneno=4242444268l;
		ob.salary=100000;
		ob.printdtls();
		System.out.println("Departments : "+(ob.dept="Testing"));
		
		Employee ob2= new Employee();
		ob2.name="Gildon";
				ob2.age=24;
		ob2.address="kochi";
		ob.phoneno=4242444268l;
		ob.salary=100000;
		ob.printdtls();
		System.out.println("Departments : "+(ob.dept="Testing"));		
		
	}

}
