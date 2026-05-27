package basicjava;

import java.util.Scanner;

public class MultidimentiaonArrays {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int[][] ar=new int[2][3];
		
		System.out.println("Enter array element");
		
		for(int i=0;i<2;i++)
		{
		 for(int j=0;j<3;j++) 
		 {
			 ar[i][j]=sc.nextInt();		 
		 }
		}
	for(int i=0;i<2;i++)
	{
		for(int j=0;j<3;j++)
		{
			System.out.println(ar[i][j]+" ");
		}
		System.out.println();
	}

	}

}
