package basicjava;

public class operators {

	public static void main(String[] args) {
		
		// operators
		int a=20;
		int b=40;
		
		// Arithmetic operators
		System.out.println("value of a+b="+(a+b));
		System.out.println("value of a-b="+(a-b));
		System.out.println("value of a*b="+(a*b));
		System.out.println("value of a/b="+(a/b));
		System.out.println("value of a%b="+(a%b));
		
		// Relational operators
		int v1=25, v2=30;
		System.out.println("value of v1>v2="+(v1>v2));
		System.out.println("value of v1<v2="+(v1<v2));
		System.out.println("value of v1>=v2="+(v1>=v2));
		System.out.println("value of v1<=v2="+(v1<=v2));
		System.out.println("value of v1==v2="+(v1==v2));
		System.out.println("value of v1!=v2="+(v1!=v2));
		
		//Assignment operators
		System.out.println(a+=b);
		System.out.println(a-=b);
		System.out.println(a*=b);
		System.out.println(a/=b);
		
		//Logical operators
		String userName="Abc";
		String passWord="abc123";
		System.out.println((userName=="Abc")&&(passWord=="abc123"));
		System.out.println((userName=="Abc")||(passWord=="abc123"));
		System.out.println(!(userName=="Abc"));
		
		//Unary operators : ++ -- pre-increment & post-increment
		int v3=4;
		System.out.println(v3++);
        System.out.println(++v3);
        System.out.println(--v3);
        System.out.println(v3--);
        
        //Ternary operators
        int c1=10,c2=20;
        String s1=c1>c2?"c1 is greater":"c2 isgreater";
        System.out.println(s1);

		
        System.out.println(++v3);




	}

}
