package basicjava;

public class CountLength {

	public static void main(String[] args) {
		
		int number=123450;
		int length=0;
		
		    while(number>0)
		    {
		    	number=number/10;
		    	length++;
		    }
		    System.out.println(length);

	}

}
