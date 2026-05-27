package basicjava;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		//Armstrong Number
		int a=123;
		int sum=0;
		int temp=a;
		int reminder=0;
		
		while(a>0) {
			reminder=a%10;
			sum=sum+reminder*reminder*reminder;
			a=a/10;
			
			
		}
		if(sum==temp)
		{
			System.out.println("Entered number is an armstrong number");
		}
		else
		{
			System.out.println("Entered number is not an armstrong number");
		}
			
		
		
		

	}

}
