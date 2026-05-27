package basicjava;

import java.util.Scanner;

public class VowelCounts {

	public static void main(String[] args) {
		// 
		Scanner sc=new Scanner(System.in);
			System.out.println("Enter a string : ");
			String s=sc.nextLine();// hello
			int vowelCount=0;
			char [] c=s.toCharArray();// he 11 o
			
			for (char temp:c) // he
			
			if (temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u'||temp=='A'||temp=='E'||temp=='I'||temp=='O'||temp=='U') {
				vowelCount++;
			}

			System.out.println(" Vowel count : " +vowelCount);
		
			
		
	}

}
