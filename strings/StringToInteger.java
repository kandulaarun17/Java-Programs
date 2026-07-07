package strings;

public class StringToInteger {

	public static void main(String[] args) {
		String s = "123456";
		Integer a = Integer.valueOf(s);
		System.out.println(a instanceof Integer);
		int b = Integer.parseInt(s);
		System.out.println(b + 100);

	}

}
