package basicjava;

import java.util.Scanner;

public class ArrayString {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter quantity : ");
		int quantity=sc.nextInt();
		
		
		String[] ar=new String[quantity];
		
		System.out.println("Enter name of fruit : ");
		
		for(int i=0;i<quantity;i++) {
			ar[i] =sc.next();
			
		}
		for(int i=0;i<quantity;i++) {
			System.out.println(ar[i]);
			
		}


	}

}
