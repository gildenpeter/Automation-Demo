package basicjava;

import java.util.Scanner;

public class Marks {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size : ");
		int arraySize=sc.nextInt();
		int[] markArray=new int[arraySize];
		System.out.println("Enter the mark : ");
		int sum=0;
		
        for(int i=0;i<arraySize;i++) {
        	markArray[i]=sc.nextInt();        }
	
	for(int i=0;i<arraySize;i++){
		sum=sum+markArray[i];
	
	}
	System.out.println("sum of marks : "+sum);
	System.out.println("avg of marks : "+sum/arraySize);
	

}
}