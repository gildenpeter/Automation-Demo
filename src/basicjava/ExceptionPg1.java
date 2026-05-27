package basicjava;

public class ExceptionPg1 {
	
	public static void main(String[] args) {
		//try-catch Method
		try {
			
		int a=40, b=0;
		int c=a/b;
		System.out.println(c);
		}
		catch(Exception g) {
			System.out.println("omfi ne");
		}
		try {
			String name=null;
			System.out.println(name.length());
			System.out.println(name);
		}
		catch(Exception g1) {
			System.out.println(g1.getMessage());
		}
	}

}
