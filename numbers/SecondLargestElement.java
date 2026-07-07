package numbers;

public class SecondLargestElement {
	static int secondLargest(int arr[]) {
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];
			} else if (arr[i] != largest && arr[i] > secondLargest) {
				secondLargest = arr[i];
			}
		}
		return (secondLargest != Integer.MIN_VALUE) ? secondLargest : -1;
	}

	public static void main(String[] args) {
		int arr[] = { 10, 10, 10 };
		System.out.println(secondLargest(arr));

	}

}
