package strings;

public class RemoveCharacter {

	public static void main(String[] args) {
		String s = "Automation Testing";
		char remove = 'i';
		String res = "";
		boolean removed = false;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == remove && !removed) {
				removed = true;
				continue;
			}
			res += ch;
		}
		System.out.println(res);
	}

}
