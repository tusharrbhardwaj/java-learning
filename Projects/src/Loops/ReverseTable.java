package Loops;

import java.util.Scanner;

public abstract class ReverseTable {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("This program print the table of any number you want until times 10 BUT IN REVERSE ORDER");
		System.out.print("Enter the number that you want table for : ");

		int num = scan.nextInt();
		for(int i = 10; i>0; i--) {
			System.out.printf("%d x %d = %d\n", num, i, num * i);
		}

	}
}
