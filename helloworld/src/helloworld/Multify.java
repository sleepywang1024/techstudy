package helloworld;

public class Multify {

	public static void main(String[] args) {
		assert mul(123, 456) == 123 * 456;
		assert mul(1, 456) == 1 * 456;
		assert mul(123, 1) == 123 * 1;
		assert mul(0, 456) == 0 * 456;
		assert mul(123, 0) == 123 * 0;

		assert mul(-123, 456) == -123 * 456;
		assert mul(-123, -456) == -123 * -456;

		System.out.println("exit");
	}

	public static long mul(long x, long x2) {
		long y = x2 > 0 ? x2 : -x2;

		long weight = x;
		long current = 0;

		while (y  != 0) {

			if ((y & 0b1) != 0) {
				current += weight;
			}

			y >>= 1;
			weight <<= 1;
		}

		return x2 > 0 ? current : -current;
	}

}
