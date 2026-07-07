package arrays;

import java.util.Arrays;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		int nums[] = { 1, 0, 2, 0, 3, 0 };
		int index = 0;
		for (int num : nums) {
			if (num != 0) {
				nums[index++] = num;
			}
		}
		for (int i = index; i < nums.length; i++) {
			nums[index++] = 0;
		}
		System.out.println(Arrays.toString(nums));

		int arr[] = { 1, 0, 2, 0, 3, 0 };

		int idx = arr.length - 1;
		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[i] != 0) {
				arr[idx--] = arr[i];
			}
		}
		for (int i = idx; i >= 0; i--) {
			arr[idx--] = 0;
		}
		System.out.println(Arrays.toString(arr));
	}

}
