package strings;

public class TwiceCharacter {

	public static void main(String[] args) {
		String s = "Automation Testing";
		String result = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			result = result + ch + ch;
		}
		System.out.println(result);
	}

}
