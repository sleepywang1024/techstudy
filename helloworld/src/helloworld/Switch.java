package helloworld;

import java.util.ArrayList;
import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		System.out.println(10 / 2);

		for (Integer in : read()) {
			System.out.println(Cal(in));
		}
	}

	public static int Cal(int num) {
		return num >= 2 ? Cal(num - 2) + 1 : 0;
	}

	public static Integer[] read() {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> list = new ArrayList<>();

		while (true) {
			int num = sc.nextInt();
			if (num == 0)
				break; 

			list.add(num);
		}

		sc.close();

		Integer[] a = new Integer[list.size()];
		return list.toArray(a);
	}

}
