package strings;

public class RemoveSpecialCharacters {

	public static void main(String[] args) {
		String s = "Automation Testing @!123";
		String result = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (!Character.isSpace(ch) && !Character.isLetterOrDigit(ch)) {
				continue;
			} else {
				result += ch;
			}
		}
		System.out.println(result);

	}

}
