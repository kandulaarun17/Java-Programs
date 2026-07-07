package numbers;

public class Sum_Numbers_Digits {
	public static void main(String[] args) {
		int num = 1275;
		int sum = 0;
		int count = 0;
		while (num != 0) {
			int digit = num % 10;
			sum += digit;
			count++;
			num /= 10;
		}
		System.out.println("Sum:" + sum);
		System.out.println("Count:" + count);
	}
}
