package Loops;

public abstract class Problem9 {

	public static void main(String[] args) {
		int num = 20;
		int sum = 0;
		
		for (int i = 1; i<=num ; i++) {
			if (i%8 ==0) {
				sum += i;
			}
		}
		System.out.println(sum);
	}

}
