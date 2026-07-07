package arrays;

public class AlternativePattern {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
		int left = 0;
		int right = arr.length - 1;
		while (left <= right) {
			if (arr[left] != arr[right]) {
				System.out.print(arr[right] + " ");
				System.out.print(arr[left] + " ");
			} else {
				System.out.print(arr[left] + " ");
			}
			left++;
			right--;
		}

	}

}
