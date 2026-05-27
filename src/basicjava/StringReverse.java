package basicjava;

import java.util.Scanner;

public class StringReverse {

	public static void main(String[] args) {
		// 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string  : ");
		 String s = sc.nextLine();
		 int leng=s.length();
		 
		 String Reversed= "";
		 for(int i=s.length()-1;i>=0;i--) {
			 Reversed=Reversed+s.charAt(i);
			 System.out.println("Reversed string= "+Reversed);
		 }
		 if(s.equalsIgnoreCase(Reversed)) {
			 System.out.println("Entered string is palindrome");
		 }
		 else {
			 System.out.println("Entered string is not a palindrome");
		 }
	        
	}

}
