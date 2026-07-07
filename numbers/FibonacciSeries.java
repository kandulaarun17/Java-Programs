package numbers;

public class FibonacciSeries {
	static int fib(int num) {
		if (num == 0) {
			return 0;
		}
		if (num == 1) {
			return 1;
		}
		return fib(num - 1) + fib(num - 2);
	}

	public static void main(String[] args) {
		for (int i = 0; i <= 10; i++) {
			System.out.println(fib(i));
		}

	}

}
