package helloworld;

import java.util.Scanner;

public class Shudu {

	public static void main(String[] args) {
		int[][] m = new int[9][9];
		Scanner sc = new Scanner(System.in);
		while (true) {
			/*
			 * for (int i = 0; i < m.length; i++) { for (int j = 0; j < m[i].length; j++) {
			 * 
			 * m[i][j] = sc.nextInt(); } }
			 */

			for (int i = 0; i < 81; i++)
				m[i / 9][i % 9] = sc.nextInt();

			fill(m, 0);

			// if (input.isEmpty())
			break;
		}

		System.out.println("exit!");
		sc.close();
	}

	public static boolean fill(int[][] m, int i) {
		while (i < 81 && m[i / 9][i % 9] != 0)
			i++;

		if (i == 81) {
			print(m);
			return true;
		}

		// need to fill
		int x = i / 9;
		int y = i % 9;
		for (int v = 1; v <= 9; v++) {
			if (check(m, x, y, v)) {
				m[x][y] = v;
				fill(m, i); // drill down logically
				m[x][y] = 0; // restore the context for next drill down or up
			}
		}

		// 对于m[i][j]，试过了每一个潜在数值，能走到这里一定找不到更多了数独了。
		return false;

	}
	public static void print(int[][] m) {
		System.out.println("the result as below:");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				System.out.print(m[i][j]);
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static boolean check(int[][] m, int x, int y, int val) {

		for (int i = 0; i < m.length; i++) {
			if (i != x && m[i][y] == val)
				return false;
		}

		for (int j = 0; j < m.length; j++) {
			if (j != y && m[x][j] == val)
				return false;
		}

		int xx = (x / 3) * 3;
		int yy = (y / 3) * 3;

		for (int i = xx; i < xx + 3; i++) {
			for (int j = yy; j < yy + 3; j++) {

				if ((i != x || j != x) && m[i][j] == val)
					return false;
			}

		}

		return true;
	}
	
	public static boolean fill4(int[][] m, int i, int j) {
		finded: while (i < m.length) {
			while (j < m[i].length) {
				if (m[i][j] != 0) {
					j++;
					continue;
				} else
					break finded;
			}

			j = 0;
			i++;
		}

		if (i == m.length) {
			// j === 0
			print(m);
			return true;
		}

		// need to fill
		for (int v = 1; v <= 9; v++) {
			if (check(m, i, j, v)) {
				int[][] mm = clone(m);
				mm[i][j] = v;
				fill4(mm, i, j); // drill down logically
			}
		}

		// 对于m[i][j]，试过了每一个潜在数值，能走到这里一定找不到了。
		return false;

	}

	public static boolean fill3(int[][] m, int x, int y) {
		if (x == 8 && y == 8 && m[x][y] != 0) {
			print(m);
			return true;
		}

		int j = y;
		for (int i = x; i < m.length; i++) {

			while (j < m[i].length) {

				if (m[i][j] != 0) {
					j++;
					continue;
				}

				// need to fill
				for (int v = 1; v <= 9; v++) {
					boolean r = check(m, i, j, v);

					if (r) {
						int[][] mm = clone(m);
						mm[i][j] = v;

						boolean b = fill3(mm, i, j);
					}
				}
				// 对于m[i][j]，试过了每一个潜在数值，能走到这里一定找不到了。
				return false;
			}

			j = 0;

		}

		if (m[8][8] == 0) {
			return false;
		}

//		print(m);
		return true;
	}

	public static boolean fill2(int[][] m, int x, int y) {
		if (x == 8 && y == 8 && m[x][y] != 0) {
			print(m);
			return true;
		}

		int j = y;
		for (int i = x; i < m.length; i++) {

			while (j < m[i].length) {

				if (m[i][j] != 0) {
					j++;
					continue;
				}
				// need to fill
				for (int v = 1; v <= 9; v++) {
					boolean r = check(m, i, j, v);

					if (r) {
						m[i][j] = v;

						int[][] mm = m;// clone(m);

						// boolean b = fill(mm, i + (j == 8 ? 1 : 0), j == 8 ? 0 : j + 1);
						boolean b = fill2(mm, i, j);
						if (!b) {
							m[i][j] = 0;
						}
					}
				}

				// don't exist any
				if (m[i][j] == 0) {
					return false;
				}

				j++;
			}
			j = 0;

		}

		if (m[8][8] == 0) {
			return false;
		}

//		print(m);
		return true;
	}

	public static boolean fill1(int[][] m, int x, int y) {
		if (x == 8 && y == 8 && m[x][y] != 0) {
			print(m);
			return true;
		}

		int j = y;
		for (int i = x; i < m.length; i++) {

			while (j < m[i].length) {

				if (m[i][j] != 0) {
					j++;
					continue;
				}
				// need to fill
				for (int v = 1; v <= 9; v++) {
					boolean r = check(m, i, j, v);

					if (r) {
						m[i][j] = v;

						int[][] mm = clone(m);

						fill1(mm, i, j);
					}
				}

				// don't exist any
				if (m[i][j] == 0) {
					return false;
				}

				j++;
			}
			j = 0;

		}

		if (m[8][8] == 0) {
			return false;
		}

//		print(m);
		return true;
	}



	public static void init(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = 0;
			}
		}
	}

	public static int[][] clone(int[][] m) {
		int[][] t = new int[m.length][m[0].length];
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				t[i][j] = m[i][j];
			}
		}
		return t;
	}

}
