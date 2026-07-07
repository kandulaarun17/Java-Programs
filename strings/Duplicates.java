package strings;

import java.util.HashMap;
import java.util.Map;

public class Duplicates {

	public static void main(String[] args) {
		String s = "Automation Testing";
		Map<Character, Integer> m = new HashMap<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch != ' ') {
				m.put(ch, m.getOrDefault(ch, 0) + 1);
			}
		}
		for (Map.Entry<Character, Integer> entry : m.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + "->" + entry.getValue());
			}
		}
	}

}
