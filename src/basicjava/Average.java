package basicjava;

import java.util.Scanner;

public class Average {

	public static void main(String[] args) {
		
		// Average of a number
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            sum += sc.nextInt();
        }
        double avg = sum / 10.0;
        System.out.println("Average = " + avg);

	}

}
