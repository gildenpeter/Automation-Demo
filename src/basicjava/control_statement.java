package basicjava;

public class control_statement {

	public static void main(String[] args) {
		
		
		//Decision statements
		
		//if statement
		int a=0;
		int b=8;
		int c=10;
		
		if(a>0){
			System.out.println("a is positive number");
		}
		else if (a==0) {
			System.out.println("zero");
		}
		else{
			System.out.println("a is negative number");
		}
		
		if(a%2==0) {
			System.out.println("even="+a);
		}
		else {
			System.out.println("odd="+a);
		
		}
		
		if(a>b && a>c) {
			System.out.println("a is greater");
		}
		else if(b>a && b>c) {
			System.out.println("b is greater");
		}
		else if(c>a && c>b) {
			System.out.println("c is greater");
		}
		else {
			System.out.println("all are same");
		}
		
		//Nested if 
		int age=18;
		int weight=50;
		
		if(age >=18) {
			if(weight>=50) {
				System.out.println("eligible");
			}
			else {
				System.out.println("not eligible");
			}
		}
		else {
			System.out.println("not eligible");
		}
			
	}	

}


        
          
        