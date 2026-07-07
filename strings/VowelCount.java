package strings;

public class VowelCount {

	public static void main(String[] args) {
		String s = "Automation Testing";
		int vowels = 0;
		int consonants = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if ("aeiouAEIOU".indexOf(ch) != -1) {
				vowels++;
			} else if (Character.isLetter(ch)) {
				consonants++;
			}
		}
		
		System.out.println(vowels);
		System.out.println(consonants);
	}

}
