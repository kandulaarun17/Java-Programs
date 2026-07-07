package strings;

import java.util.HashMap;
import java.util.Map;

public class ConvertCharCount {

	public static void main(String[] args) {
		String s = "aaaabbbcc";
		Map<Character, Integer> m = new HashMap<>();
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			m.put(ch, m.getOrDefault(ch, 0) + 1);
		}
		for (Map.Entry<Character, Integer> entry : m.entrySet()) {
			System.out.print(entry.getKey() + "" + entry.getValue());
		}
	}

}
