package TesPractice;
import java.util.Scanner;

public abstract class StringOperations {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
//		// Question 1
//		String name = "Tushar";
//		System.out.printf("The converted name is %s\n ", name.toLowerCase());
//		
//		
//		// Quesiton 2
//		String newstr = "Tushar is a good boy";
//		System.out.printf("Text with replaced spaces to '_' : %s", newstr.replace(" ", "_"));
		
		
		// Question 3 
		
//		String letter = "Dear %s , Thankyou very much for your help!";
//		
//		System.out.print("Enter the name that you want to fill in the letter : ");
//		String name = scan.next();
//		
//		System.out.printf(letter,name);
		
		
		// Question 5
		
//		String letter = "Dear Tushar,\n \t You are doing good.\n \t Keep it up!";
//		
//		System.out.println(letter);
	
		// Question 4
		String newstr = "This string contains  double and triple spaces";
		
		System.out.println(newstr.indexOf("  "));
		System.out.println(newstr.indexOf("   "));
	}

}
