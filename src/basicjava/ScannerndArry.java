package basicjava;

import java.util.Scanner;

public class ScannerndArry {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int arraysize=sc.nextInt();
		
		int[]ar=new int[arraysize];
		
		System.out.println("Enter array element : ");
		
		for(int i=0;i<arraysize;i++) {
			ar[i]=sc.nextInt();
		}
		for(int i=0;i<=arraysize-1;i++) {
			System.out.println(ar[i]);
		}

	}

}
