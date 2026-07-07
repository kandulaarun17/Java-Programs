package arrays;

public class MissingNumber {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 4, 5, 6 };
		int n = arr.length + 1;
		// Approach 1
//		int total = n * (n + 1) / 2;
//		System.out.println(total);
//		int sum = 0;
//		for (int num : arr) {
//			sum += num;
//		}
//		System.out.println(total - sum);

		int xor1 = 0;
		int xor2 = 0;
		for (int i = 1; i <= n; i++) {
			xor1 ^= i;
		}
		for (int num : arr) {
			xor2 ^= num;
		}
		System.out.println(xor1 ^ xor2);
	}

}
