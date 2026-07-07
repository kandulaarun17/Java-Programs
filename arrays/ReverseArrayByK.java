package arrays;

public class ReverseArrayByK {
	static void reverse(int arr[], int s, int e) {
		while (s < e) {
			int temp = arr[s];
			arr[s] = arr[e];
			arr[e] = temp;
			s++;
			e--;
		}

	}

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		int n = arr.length;
		int k = 2;
		k = k % n;

		reverse(arr, 0, n - 1);
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		reverse(arr, 0, k - 1);
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		reverse(arr, k, n - 1);
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
