package arrays;

public class PeakElement {
	static int peakElement(int arr[]) {
		int low = 0;
		int high = arr.length - 1;
		while (low < high) {
			int mid = (low + high) / 2;
			if (arr[mid] < arr[mid + 1]) {
				low = mid + 1;
			} else {
				high = mid;
			}
		}
		return arr[low];
	}

	public static void main(String[] args) {
		int arr[] = { 7, 65, 5, 35, 98, 39, 9, 27 };
		int result = peakElement(arr);
		System.out.println(result);

	}

}
