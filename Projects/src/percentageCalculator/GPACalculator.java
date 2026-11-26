package percentageCalculator;

import java.util.Scanner;

public abstract class GPACalculator {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("This is GPA calcultor, Enter your marks and see how much GPA you scored !!");
		System.out.println("Note that we assuming the GPA Scale to be 4 ");
		
		System.out.println("Enter your marks for subject 1 : ");

		float sub1 = scan.nextFloat();

		System.out.println("Enter your marks for subject 2 : ");

		float sub2 = scan.nextFloat();

		System.out.println("Enter your marks for subject 3 : ");

		float sub3 = scan.nextFloat();
		
		float total = sub1+sub2+sub3;
		
		int totalmarks = 300;
		
		float percentage = total/totalmarks;
		
		float gpa = percentage*4;
		
		System.out.println("GPA from marks obtained = " + gpa + "GPA");
		
		
				
		
		
	}

}
