package arrays;

import java.util.LinkedHashSet;
import java.util.Set;

public class CommonElements {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 6 };
		int b[] = { 3, 4, 6, 7, 8 };

		Set<Integer> s = new LinkedHashSet<>();
		for (int num : a) {
			s.add(num);
		}

		for (int num : b) {
			if (s.contains(num)) {
				System.out.println(num);
			}
		}

	}

}
