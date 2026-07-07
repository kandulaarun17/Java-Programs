package strings;

public class Anagram {
	static boolean isAnagram(String s1,String s2) {
		if(s1.length()!=s2.length()) {
			return false;
		}
		int freq[] = new int[128];
		for(int i=0;i<s1.length();i++) {
			freq[s1.charAt(i)]++;
			freq[s2.charAt(i)]--;
		}
		for(int num:freq) {
			if(num!=0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		String s1 = "Listen";
		String s2 = "Silent";
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		if(isAnagram(s1,s2)) {
			System.out.println("Both are Anagram Strings");
		}
		else {
			System.out.println("Not Anagrams");
		}
	}

}
