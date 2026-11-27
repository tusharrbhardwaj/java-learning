package ConditionalPractice;
import java.util.Scanner;

public abstract class IncometaxCalculator {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter your Orignal Salary here : ");
		float salary = scan.nextFloat();
		float tax = 0;
		
		
		if(salary <= 250000) {
			tax= 0;
		}
		else if (salary<=500000) {
			tax = 0.05f * (salary - 250000);
		}
		else if (salary<=1000000) {
			tax = 0.05f * 250000;
			tax += 0.2f * (salary - 500000);
		}
		else {
			tax = (0.05f * 250000);
			tax += 0.2f * 500000;
			tax += 0.3f * (salary - 1000000);
		}
		
		System.out.printf("Your Burruto is %.2f \n However your salary after tax deduction is %.2f\n"
				, salary, salary-tax);
		
		System.out.printf("Income tax paid by the employer is %.2f", tax);
	}

}
