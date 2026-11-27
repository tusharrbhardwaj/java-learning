package ConditionalPractice;
import java.util.Scanner;

public class IfElseStatements {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This program is to check if you are allowed to consume alcohol in India");
		System.out.print("Enter your age as of your aadhar : ");
		byte age = scan.nextByte();
		
		
		if (age>=21) {
			System.out.println("Yes Sir ! You can drink as you like :)\n But hide from your parents or we'll never meet again :(");
			
		}else {
			System.out.println("You are just a baby, Save yourself from this shit");
		}

	}

}
