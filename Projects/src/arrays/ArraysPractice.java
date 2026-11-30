package arrays;
import java.util.Scanner;

public abstract class ArraysPractice {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		// Question 1
		
		float [] arr = {25.3f, 25.3f, 25.3f, 25.3f, 25.3f};
//		float sum = 0;
//		
//		for (int i = 0; i<arr.length; i++) {
//			sum += arr[0];
//		};
//		
//		System.out.println(sum);
		
		// Question 2
		
//		System.out.println("This program is to check if the number inputed by the user exists in the array or not.");
//		
//		System.out.print("Enter the number you want to check for : ");
//		float num = scan.nextFloat();
//		boolean found = false;
//		
//		for (int i =0; i<arr.length; i++) {
//			if(num == arr[i]) {
//				System.out.println("Entered number exists in the array");
//				found = true;
//				break;
//			}
//			
//		}
//		
//		if (found != true) {
//			System.out.println("Entered number DOES NOT exists in the array.");
//		}
		
		
		// Question 3
		// calculating average from the given values in the array using for each loop of java
//		float sum = 0;
//		
//		for (float marks : arr) {
//			sum += marks;
//			
//		}
//		
//		float avg = sum/arr.length;
//		
//		System.out.printf("The sum of the given array is : %.2f",avg);
		
		
		
		// Question 4
		//Writing a program to add two matrices of size 2 x 3
		
		
		int [][] matrix1 = {{1,2,3},{4,5,6}};
		int [][] matrix2 = {{7,8,9},{10,11,12}};
		
		// this is like the following :
		/*
		 [1 2 3]   [7  8  9]      [8  10 12]
		 [4 5 6] + [10 11 12]   = [14 16 18]
		 
		 */
		int sum = 0;
		
		for(int i =0; i<matrix1.length;i++) {
			System.out.print("[");
			for (int j = 0; j<matrix1[i].length; j++) {
				sum = matrix1[i][j] + matrix2[i][j];
				System.out.printf(" %d ",sum);
			}
			System.out.print("]\n");
		}
		
		
	}

}
