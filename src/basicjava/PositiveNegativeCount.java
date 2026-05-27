package basicjava;

import java.util.Scanner;

public class PositiveNegativeCount {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
        System.out.println("enter size : ");
		int arraySize=sc.nextInt();
		int[] ar=new int[arraySize];
		int pc=0;
		int nc=0;
		int zc=0;
		
		System.out.println("enter number : ");
		
		for(int i=0;i<arraySize;i++) 
		{
			ar[i]=sc.nextInt();
			
			if(ar[i]>0)
			{
				pc++;
			}
			else if(ar[i]<0) 
			{
				nc++;
			}
			else 
			{
				zc++;
			}
		}
		System.out.println("count of positive number : "+pc);
		System.out.println("count of nevative number : "+nc);
		System.out.println("count of zeroes : "+zc);

		
	}

}
