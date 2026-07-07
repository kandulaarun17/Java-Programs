package strings;

public class FirstLastNonRepeatedChar {

	public static void main(String[] args) {
		String s = "swiss";
		int freq[] = new int[256];
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			freq[ch]++;
		}
		for (int i = 0; i < s.length(); i++) {
			if (freq[s.charAt(i)] == 1) {
				System.out.println("First Non Repeated Character: " + s.charAt(i));
				break;
			}
		}
		for (int i = s.length() - 1; i >= 0; i--) {
			if (freq[s.charAt(i)] == 1) {
				System.out.println("Last Non Repeated Character: " + s.charAt(i));
				break;
			}
		}
	}

}
