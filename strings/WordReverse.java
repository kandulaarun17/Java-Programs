package strings;

public class WordReverse {
	static String reverse(String word) {
		String res = "";
		for (int i = 0; i < word.length(); i++) {
			char ch = word.charAt(i);
			res = ch + res;
		}
		return res;
	}

	public static void main(String[] args) {
		String s = "Java Selenium Automation Testing";
		String str[] = s.split(" ");
		String res = "";
		for (int i = 0; i < str.length; i++) {
			String word = str[i];
			res += reverse(word);
			if (i < str.length - 1) {
				res += " ";
			}
		}
		System.out.println(res);
	}

}
