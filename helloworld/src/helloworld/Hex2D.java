package helloworld;

import java.util.Scanner;

public class Hex2D {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println(" input here\r\n ");

		while (true) {
			String hexStr = sc.nextLine();
			if (hexStr.isEmpty())
				break;

			convert(hexStr);
		}

		sc.close();

		System.out.println(" end here\r\n ");

	}

	public static void convert(String hexStr) {
		int current = 0;

		for (int i = 0; i < hexStr.length(); i++) {
			char c = hexStr.charAt(i);
			long val = 0;
			if (c >= '0' && c <= '9')
				val = c - '0';
			else if (c >= 'a' && c <= 'f')
				val = c - 'a' + 10;
			else if (c >= 'A' && c <= 'F')
				val = c - 'A' + 10;
			else
				;// System.out.println("error input " + hexStr);

			current = current << 4;

			current += val;
		}

		System.out.println(current);
	}

}
