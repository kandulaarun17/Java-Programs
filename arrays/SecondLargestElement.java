package arrays;

public class SecondLargestElement {
	static int secondLargest(int arr[], int n) {
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		for (int i = 0; i < n; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] > secondLargest && arr[i] != largest) {
				secondLargest = arr[i];
			}
		}
		return (secondLargest != Integer.MIN_VALUE) ? secondLargest : -1;
	}

	public static void main(String[] args) {
		int arr[] = { 11, 8, 9, 13, 17, 23, 18, 21, 23 };
		int n = arr.length;
		System.out.println("Second Largest Element: " + secondLargest(arr, n));

	}

}
