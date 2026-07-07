package numbers;

public class Decimal_To_Binary {

	public static void main(String[] args) {
		int num = 7;
		String result = "";
		while (num != 0) {
			int binary = num % 2;
			result = binary + result;
			num /= 2;
		}
		int value = Integer.valueOf(result);
		System.out.println(value);

	}

}
