package basicjava;

public class ab {

	public static void main(String[] args) {
		 
		int a12=5;
		int b12=10;
		
		 a12=a12+b12;
		 b12=a12-b12;
		 a12=a12-b12;
		
		System.out.println("a12="+a12);
		System.out.println("b12="+b12);
		
		
		int a=5;
		int b=10;
		int temp;
		
		temp=a;
		a=b;
		b=temp;
		
		System.out.println(a);
		System.out.println(b);
		
		System.out.println("value of a after swapping :"+a);
		System.out.println("value of b after swapping :"+b);

	}

}
