package Loops;

import java.util.Scanner;

public abstract class ForLoop {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.println("This program prints odd number from 0 to the maximum natural number inputed by user");

		System.out.print("Enter the max number until which you want the odd numbers : ");
		int max = scan.nextInt();

		System.out.printf("Odd numbers from 0 to %d\n", max);

		for (int i = 0; i <= max; i++) {
			if (i % 2 != 0) {
				System.out.println(i);
			}
		}
		
		
		// PROGRAM TO PRINT FIRST N ODD NUMBERS
		System.out.print("Enter 'n' to print first n odd number : ");
		int n = scan.nextInt();
		System.out.printf("First %d odd numbers are : \n",n);
		for (int i = 0; i<n; i++) {
			System.out.println(2*i+1);
		}

	}

}
