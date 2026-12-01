package arrays;

public abstract class SortedArrayFinder {

	public static void main(String[] args) {
		System.out.println("This Program is to find if the given array is sorted or not");
		
		int[] arr = { 10, 89998989, 99999, 3, 6 };
		
//		float [] arr = {25.3f, 25.3f, 25.3f, 25.3f, 25.3f};
//		
//		int[] arr = { 1,2,3,4,5};
		
		boolean sorted = true;
		
		
		for (int i = 1; i<arr.length; i++) {
			if(arr[i]< arr[i-1]) {
				sorted = false;
			}
		}
		
		if(sorted != false) {
			System.out.println("The given array is sorted");
		}else {
			System.out.println("This Array is not sorted");
		}
		
		
	}

}
