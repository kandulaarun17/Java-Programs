package arrays;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthElement {

	public static void main(String[] args) {
		int arr[] = { 10, 25, 17, 15, 54, 30, 25 };
		int k = 3;
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		for (int num : arr) {
			pq.add(num);
			if (pq.size() > k) {
				pq.poll();
			}
		}
		System.out.println(pq.peek());

	}

}
