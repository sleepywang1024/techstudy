package helloworld;

import java.util.Scanner;

public class Hello {
//https://blog.csdn.net/qq_40147863/article/details/82818813
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello world");
		int v[] = { 6, 3, 5, 4, 6 };
		int w[] = { 2, 2, 6, 5, 4 };
		int wol = 10;

		int ret = tradeoff(v, w, 0, wol);
		System.out.println("tradeoff : " + ret);

		int c[][] = BackPack_Solution(wol, v.length, w, v);
		System.out.println("BackPack_Solution :" + c[c.length - 1][c[0].length - 1]);
//		Scanner s = new Scanner(System.in);
//		s.next();
		System.out.println("end");
	}

	public static int tradeoff(int v[], int w[], int start, int wol) {
		
		wol++;
		
		int[] m = new int[v.length * wol];
		for (int i = 0; i < m.length; i++) {
			int iv = i / wol;// 前iv件产品中选择
			int iw = i % wol; // 最大可携带重量

			if (w[iv] > iw) { // 当前这件装不进来
				m[i] = iv > 0 ? m[(iv - 1) * wol + iw] : 0;

			} else {

				int in = v[iv] + (iv > 0 ? m[(iv - 1) * wol + iw - w[iv]] : 0);

				int out = iv > 0 ? m[(iv - 1) * wol + iw] : 0;

				m[i] = in > out ? in : out;
			}

		}

		return m[m.length - 1];
	}

	// 最佳算法
	public static int tradeoff1(int v[], int w[], int start, int wol) {
		if (start >= v.length || wol <= 0)
			return 0;

		int in = 0;
		if (w[start] <= wol)
			in = v[start] + tradeoff1(v, w, start + 1, wol - w[start]);

		int out = tradeoff1(v, w, start + 1, wol);

		return in > out ? in : out;
	}

	public static int tradeoff2(int v[], int w[], int start, int wol) {
		if (start >= v.length)
			return 0; // 装不下了

		if (w[start] > wol)
			return tradeoff2(v, w, start + 1, wol);

		int in = tradeoff2(v, w, start + 1, wol - w[start]);

		int out = tradeoff2(v, w, start + 1, wol);

		return v[start] + in > out ? v[start] + in : out;
	}

	public static int[][] BackPack_Solution(int m, int n, int[] w, int[] v) {
		// c[i][v]表示前i件物品恰放入一个重量为m的背包可以获得的最大价值
		int c[][] = new int[n + 1][m + 1];
		for (int i = 0; i < n + 1; i++)
			c[i][0] = 0;
		for (int j = 0; j < m + 1; j++)
			c[0][j] = 0;

		for (int i = 1; i < n + 1; i++) {
			for (int j = 1; j < m + 1; j++) {
				// 当物品为i件重量为j时，如果第i件的重量(w[i-1])小于重量j时，c[i][j]为下列两种情况之一：
				// (1)物品i不放入背包中，所以c[i][j]为c[i-1][j]的值
				// (2)物品i放入背包中，则背包剩余重量为j-w[i-1],所以c[i][j]为c[i-1][j-w[i-1]]的值加上当前物品i的价值
				if (w[i - 1] <= j) {
					if (c[i - 1][j] < (c[i - 1][j - w[i - 1]] + v[i - 1]))
						c[i][j] = c[i - 1][j - w[i - 1]] + v[i - 1];
					else
						c[i][j] = c[i - 1][j];
				} else
					c[i][j] = c[i - 1][j];
			}
		}
		return c;
	}

}
