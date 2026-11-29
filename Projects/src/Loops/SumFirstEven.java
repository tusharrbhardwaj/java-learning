package Loops;
import java.util.Scanner;

class SumFirstEven {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This program is to sum the first n even integer");
		System.out.print("Enter the value of n : ");
		
		int n = scan.nextInt();
		int sum = 0;
		
		for (int i = 1; i<n; i++) {
			int even = 2*i;
			sum = sum + even;
		}
		
		System.out.printf("The sum of first %d even number is %d",n,sum);
		
	}

}
