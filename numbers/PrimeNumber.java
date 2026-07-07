package numbers;

public class PrimeNumber {
	static boolean isPrime(int num) {
		if (num <= 1) {
			return false;
		}
		if (num == 2) {
			return true;
		}
		for (int i = 3; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		int num = 17;
		if (isPrime(num)) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not Prime Number");
		}

	}

}
