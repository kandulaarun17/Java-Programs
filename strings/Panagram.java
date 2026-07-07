package strings;

public class Panagram {
	static boolean isPangram(String s) {
		int count = 0;
		boolean check[] = new boolean[128];
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (!check[ch] && Character.isLetter(ch)) {
				check[ch] = true;
				count++;
			}
		}
		return count == 26;
	}

	public static void main(String[] args) {
		String s = "qwertyuioplkjhgfdsazxcvbM>";
		s = s.toLowerCase();
		if (isPangram(s)) {
			System.out.println("Panagram");
		} else {
			System.out.println("Not Panagram");
		}

	}

}
