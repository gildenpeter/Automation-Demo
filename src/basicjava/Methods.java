package basicjava;

public class Methods {
	// Method with out return type and without parameter
	public static void main(String[] args) {
		Methods ob=new Methods();
		ob.add();
		ob.sub(20, 10);
		System.out.println(ob.mul());
		System.out.println(ob.div(10, 2));
		ob.cir();
		ob.rect(5, 10);
		System.out.println(ob.tri());
		System.out.println(ob.Square(5));
		}
		public void add() {
		int a=15,b=25;
		int c=a+b;
		System.out.println(c);
	}
	// Method with out return type and with parameter
	public void sub(int a , int b) {
		int c = a-b;
		System.out.println(c);
	}
	// Method with return type and without parameter
	public int mul() {
		int a = 10 ,b = 20;
		int c = a*b;
		return c;
	}
	//  Method with return type and with parameter
	public double div(int a,int b) {
		double c=a/b;
		return c;
	}
	public void cir() {
		double r=5;
		double result=3.14*r*r;
		System.out.println("Area of circle = " +result);
	}
	public void rect(int l,int b)
	{
		int c=l*b;
		System.out.println("area of rectangle = " +c);
	}
	public double tri() {
		int h=10;
		int b=8;
		double area=0.5*b*h;
		return area;
	}
	public int Square(int a) {
		int area=a*a;
		return area;
	}
}

