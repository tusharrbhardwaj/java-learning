package arrays;

public abstract class MaxFinder {

	public static void main(String[] args) {

		System.out.println("This program is to find the maximum number from a given array");

		int[] arr = { 10, 89998989, 99999, 3, 6 };
		int max = arr[0];

		for (int i : arr) {
			if (i > max) {
				max = i;
			}
		}
		System.out.println(max);

		// for minimum

		int min = arr[0];

		for (int i : arr) {
			if (i < min) {
				min = i;
			}
		}
		System.out.println(min);
	}

}
