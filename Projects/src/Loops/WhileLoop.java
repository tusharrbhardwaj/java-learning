package Loops;
import java.util.Scanner;

public abstract class WhileLoop {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This program print the table of any number you want until times 10");
		System.out.print("Enter the number that you want table for : ");
		
		int num = scan.nextInt();
		int i = 1;
		while (i <= 10) {
			System.out.printf("%d x %d = %d\n",num, i, num*i);
			i++;
		};

	}

}
