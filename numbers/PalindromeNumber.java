package numbers;

public class PalindromeNumber {

	public static void main(String[] args) {
		int num = 1710;
		int rev = 0;
		int temp = num;
		while (temp != 0) {
			int digit = temp % 10;
			rev = (rev * 10) + digit;
			temp /= 10;
		}
		if ((rev ^ num) == 0) {
			System.out.println("Palindrome Number");
		} else {
			System.out.println("Not a Palindrome Number");
		}

	}

}
