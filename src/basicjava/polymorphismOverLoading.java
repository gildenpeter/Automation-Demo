package basicjava;
public class polymorphismOverLoading {
	public void add() {
		int a=5;
		int b=10;
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public void add(double a, double b) {
		double c=a+b;
		System.out.println(c);
	}
	

	public static void main(String[] args) {
		polymorphismOverLoading ob=new polymorphismOverLoading();
		ob.add();
		ob.add(10, 20);
		ob.add(90, 20); 

	}

}
