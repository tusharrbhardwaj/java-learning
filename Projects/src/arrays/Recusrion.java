package arrays;

public abstract class Recusrion {

	public static int factorial(int n) {
		
		if(n == 1 || n ==0) {
			return 1;
		}else {
			return (n * factorial(n-1));
		}
		
	}

	public static void main(String[] args) {
		// factorial function using recursion

		// for now lets say n = 5;

		int n = 5;
		System.out.println(factorial(4));
	}

}
