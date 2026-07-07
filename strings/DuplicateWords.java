package strings;

import java.util.HashMap;
import java.util.Map;

public class DuplicateWords {

	public static void main(String[] args) {
		String s = "Automation Testing Testing";
		String str[] = s.split(" ");
		Map<String, Integer> m = new HashMap<>();
		for (int i = 0; i < str.length; i++) {
			String word = str[i];
			m.put(word, m.getOrDefault(word,0)+1);
		}
		for (Map.Entry<String, Integer> entry : m.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + "->" + entry.getValue());
			}
		}

	}

}
