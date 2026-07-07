package strings;

public class WordCount {

	public static void main(String[] args) {
		String s = "Java Selenium Automation Testing";
		int words = s.trim().split("\\s+").length;
		System.out.println(words);

	}

}
