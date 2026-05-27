package basicjava;

import java.util.Scanner;

public class SumEvenOd {

	public static void main(String[] args) {
		
		// Even Odd
        Scanner sc = new Scanner(System.in);
        int evenSum = 0, oddSum = 0;
        System.out.println("Enter numbers (enter 0 to stop):");
        int num;
        while ((num = sc.nextInt()) != 0) {
            if (num % 2 == 0) evenSum += num;
            else oddSum += num;
        }
        System.out.println("Sum of even: " + evenSum);
        System.out.println("Sum of odd: " + oddSum);


	}

}
