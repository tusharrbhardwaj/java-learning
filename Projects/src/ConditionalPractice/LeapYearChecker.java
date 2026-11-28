package ConditionalPractice;
import java.util.Scanner;

public abstract class LeapYearChecker {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This Program is to find out if the year given by the user is a leap year or not");
		
		System.out.print("Enter the year : ");
		int year = scan.nextInt();
		
		if ((year%4 == 0 && year%100 != 0) || (year%400 == 0)) {
			System.out.printf("Yes, the year %d is leap year :)\n", year);
		}
		else {
			System.out.printf("Unfortunately the year %d is not a leap year :(", year);
		}
	}

}
