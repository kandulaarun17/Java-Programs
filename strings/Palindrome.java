package strings;

public class Palindrome {

	public static void main(String[] args) {
		String s = "racecar";
		String rev ="";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			rev = ch + rev;
		}
		if(rev.equals(s)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}

	}

}
