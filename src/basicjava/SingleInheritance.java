package basicjava;


class parent{
int  age;
String name;


	public void ParentMethod() {
	System.out.println("job");
}
}
class child extends ParentndChild {
	int quali;
	public void childMethod() {
	System.out.println("Degree");
}
	public void ParentMethod() {
		// TODO Auto-generated method stub
		
	}
}
public class SingleInheritance {
	

	public static void main(String[] args) {
		child ob=new child();
		ob.childMethod();
		ob.ParentMethod();

	}

}


