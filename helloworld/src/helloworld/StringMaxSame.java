package helloworld;

import java.util.Scanner;

public class StringMaxSame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("input in two line, press enter to exit!");

		while (true) {
			String s1 = sc.nextLine();
			if (s1.isEmpty())
				break;

			String s2 = sc.nextLine();

			max2(s1, s2);

		}
		sc.close();
		System.out.println("exit!");

	}

	public static void max2(String ss1, String ss2) {
		char[] s1 = ss1.toCharArray();
		char[] s2 = ss2.toCharArray();
		int maxcount = 0;
		int maxib = -1;
		int maxjb = -1;

		for (int i = 0; i < s1.length; i++) {
			int ii = 0;
			for (int j = 0; j < s2.length; j++) {

				ii = i;
				int jj = j;
				int count = 0;

				while (s1[ii] == s2[jj]) {
					count++;
					jj++;
					ii++;

					if (ii >= s1.length || jj >= s2.length) {
						break;
					}
				}

				if (count > maxcount) {
					maxcount = count;
					maxib = i;
					maxjb = j;
				}

				// speed up
				if (jj > s2.length)
					break;
			}
			// speed up
			if (ii > s1.length)
				break;
		}

		if (maxcount > 0) {
			String same = ss1.substring(maxib, maxib + maxcount);
			System.out.println(same);
			System.out.println("maxlength:" + maxcount + "  index in left:" + maxib + " index in right:" + maxjb);

		} else
			System.out.println("donot exists");
	}

	public static void max(String ss1, String ss2) {
		char[] s1 = ss1.toCharArray();
		char[] s2 = ss2.toCharArray();
		int maxcount = 0;
		int maxib = -1;
		int maxjb = -1;

		int i = 0;
		while (i < s1.length) {

			int j = 0;
			while (j < s2.length) {

				int ii = i;
				int jj = j;
				int count = 0;

				while (s1[ii] == s2[jj]) {
					count++;
					jj++;
					ii++;

					if (ii >= s1.length || jj >= s2.length) {
						break;
					}
				}

				if (count > maxcount) {
					maxcount = count;
					maxib = i;
					maxjb = j;
				}

				j++;
				if (j >= s2.length)
					break;
			}

			i++;
			if (i > s1.length)
				break;
		}

		if (maxcount > 0) {
			String same = ss1.substring(maxib, maxib + maxcount);
			System.out.println(same);
			System.out.println("maxlength:" + maxcount + "  index in left:" + maxib + " index in right:" + maxjb);

		} else
			System.out.println("donot exists");
	}

}
