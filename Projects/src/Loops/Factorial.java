package Loops;
import java.util.Scanner;

public abstract class Factorial {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This Program is to find the factorial of a given number");
		System.out.print("Enter the number you want to find the factorial for : ");
		
		int num = scan.nextInt();
		int factorial = 1;
		
		for (int i = 1; i<=num; i++) {
			factorial *= i;
		}
		
		// same thing using while loop
		int i = 1;
		while(i<=num) {
			factorial *= i;
			i++;
		}
		
		System.out.printf("Factorial for %d is %d", num, factorial);

	}

}
