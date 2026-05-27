package basicjava;

public class Revrese {

	public static void main(String[] args) {
		
		// Reverse of a number
		int n=1234;
		int reverse=0;
		int rem=0;
		
		while(n>0){
			 rem=n%10;
			 reverse=reverse*10+rem;
			 n=n/10;
			
		}
        System.out.println("Reverse number is:"+reverse);
	}

}
