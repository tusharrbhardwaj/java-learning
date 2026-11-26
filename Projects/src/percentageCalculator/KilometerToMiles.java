package percentageCalculator;

import java.util.Scanner;

public abstract class KilometerToMiles {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This program is to convert a value in kilometer to miles");
		
		System.out.println("Enter the value in Kilometer");
		float km = scan.nextFloat();
		
		boolean  b1 = scan.hasNextInt();
		
		//this is to check if the number input by user is int or float
		System.out.println("Is the user input integer? : " + b1);
		
		System.out.println(km + "km = " + km/1.6f + " miles");

	}

}
