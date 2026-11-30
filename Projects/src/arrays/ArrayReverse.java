package arrays;

public abstract class ArrayReverse {

	public static void main(String[] args) {
		System.out.println("This program is to reverse a given array.");
		
		int [] arr = {1,2,3,4,5};
		
		for (int i = arr.length; i>0; i--) {
			System.out.println(arr[i-1]);
		}

	}

}
