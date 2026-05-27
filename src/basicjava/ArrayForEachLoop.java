package basicjava;

import java.util.Scanner;

public class ArrayForEachLoop {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size : ");
		int size=sc.nextInt();
		sc.nextLine();
		String[] name=new String[size];
		System.out.println("Enter the numeber : ");
		
		for(int i=0;i<size;i++)
		{
			name[i]=sc.nextLine();
			
			}
		for(String temp : name)
		{
		System.out.println(temp);
	}

}
}