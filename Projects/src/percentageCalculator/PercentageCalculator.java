package percentageCalculator;

import java.util.Scanner;

public abstract class PercentageCalculator {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("This Programme is CBSE Percentage calculator");

		System.out.println("Enter your marks for subject 1 : ");

		float sub1 = scan.nextFloat();

		System.out.println("Enter your marks for subject 2 : ");

		float sub2 = scan.nextFloat();

		System.out.println("Enter your marks for subject 3 : ");

		float sub3 = scan.nextFloat();

		System.out.println("Enter your marks for subject 4 : ");

		float sub4 = scan.nextFloat();

		System.out.println("Enter your marks for subject 5 : ");

		float sub5 = scan.nextFloat();
		
		float total = sub1 + sub2 + sub3 + sub4 + sub5;
		
		float percentage = total/5;
		
		System.out.println("Total Percentage for the marks obtained = " + percentage + "%");

	}

}
