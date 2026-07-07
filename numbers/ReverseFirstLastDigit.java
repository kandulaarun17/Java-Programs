package numbers;

public class ReverseFirstLastDigit {

	public static void main(String[] args) {
		int num = 12345;
		int last = num % 10;
		int temp = num;
		int count = 0;
		while (temp != 0) {
			int digit = temp % 10;
			count++;
			temp /= 10;
		}
		int power = (int) Math.pow(10, count - 1);
		int first = num / power;
		int middle = (num % power) / 10;
		int result = last * power + middle * 10 + first;
		System.out.println(result);
	}

}
