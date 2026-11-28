package ConditionalPractice;
import java.util.Scanner;

public class WebTypeFinder {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the url here : ");
		String web = scan.next();
		
		
		if (web.endsWith(".com")) {
			System.out.println("This website is commercial");
		}
		else if(web.endsWith(".org")) {
			System.out.println("This website is organizational");
		}
		else if(web.endsWith(".in")) {
			System.out.println("This website originates from India");
		}
		
	}
}
