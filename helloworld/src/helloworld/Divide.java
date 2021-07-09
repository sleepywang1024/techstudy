package helloworld;

public class Divide {

	public static void main(String[] args) {
		long d;
		assert div(24, 7) == 24 / 7;
		assert mod(24, 7) == 24 % 7;
		
		assert div(2244, 7) == 2244 / 7;
		assert mod(2244, 7) == 2244 % 7;
		
		
		assert div(7, 24) == 7 / 24;
		assert mod(7, 24) == 7 % 24;
		
		assert div(0, 24) == 0 / 24;
		assert mod(0, 24) == 0 % 24;
		
		System.out.println("exit");
	}

	public static long div(long x, long y) {
		long current = 0;

		int len = 0;
		while (x >= y) {
			y <<= 1;
			len++;
		}

		while (len > 0) {
			y >>= 1;

			current <<= 1;
			if (x >= y) {
				x -= y;
				current += 1;
			}

			len--;
		}

		return current;
	}

	public static long mod(long x, long y) {
		long current = 0;

		int len = 0;
		while (x >= y) {
			y <<= 1;
			len++;
		}

		while (len > 0) {
			y >>= 1;

			current <<= 1;
			if (x >= y) {
				x -= y;
				current += 1;
			}

			len--;
		}

		return x;
	}
}
