package arrays;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class Duplicates {

	public static void main(String[] args) {
		int arr[] = { 5, 2, 1, 2, 3, 4, 5, 6, 7, 1, 2, 3 };
		int n = arr.length;
		int count = 0;
		// Using HashMap
		Map<Integer, Integer> m = new HashMap<>();
		for (int i = 0; i < n; i++) {
			int num = arr[i];
			m.put(num, m.getOrDefault(num, 0) + 1);
		}
		for (Map.Entry<Integer, Integer> entry : m.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + "-" + entry.getValue());
				count++;
			}
		}
		System.out.println(count);

		// LinkedHashSet
		LinkedHashSet<Integer> hs = new LinkedHashSet<>();
		for (int num : arr) {
			hs.add(num);
		}
		System.out.println(hs);

	}

}
