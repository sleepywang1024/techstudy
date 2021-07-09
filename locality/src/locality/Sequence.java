package locality;

import java.util.Random;

public class Sequence {
	private static void loopArray() {
		int[][] arrayC = new int[10000][10000];

		Random rnd = new Random(0);
		for (int i = 0; i < 10000; i++) {
			for (int j = 0; j < 10000; j++) {
				arrayC[i][j] = rnd.nextInt() % 8;
			}
		}

		long startA = System.currentTimeMillis();
		int sum1 = 0;
		for (int i = 0; i < 10000; i++) {
			for (int j = 0; j < 10000; j++) {
				sum1 += arrayC[i][j];/* outer-inner */
			}
		}
		long endA = System.currentTimeMillis();
		System.out.println("outer-inner遍历结果:" + sum1 + ", 耗时：" + (endA - startA) + "ms");

		long startB = System.currentTimeMillis();
		int sum2 = 0;
		for (int i = 0; i < 10000; i++) {
			for (int j = 0; j < 10000; j++) {
				sum2 += arrayC[j][i];/* inner-outer */
			}
		}
		long endB = System.currentTimeMillis();
		System.out.println("inner-outer遍历结果:" + sum2 + ", 耗时：" + (endB - startB) + "ms");
	}

	private static void loopArray2() {
		int size = 100;
		int[][] arrayC = new int[size][size];

		Random rnd = new Random(0);
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				arrayC[i][j] = rnd.nextInt() % 8;
			}
		}

		long startA = System.currentTimeMillis();
		int sum1 = 0;
		for (int c = 0; c < 10000; c++) {
			for (int i = 0; i < size; i++) {
				for (int j = 0; j < size; j++) {
					sum1 += arrayC[i][j];/* outer-inner */
				}
			}
		}
		
		long endA = System.currentTimeMillis();
		System.out.println("outer-inner遍历结果:" + sum1 + ", 耗时：" + (endA - startA) + "ms");

		long startB = System.currentTimeMillis();
		int sum2 = 0;

		for (int c = 0; c < 10000; c++) {
			for (int i = 0; i < size; i++) {
				for (int j = 0; j < size; j++) {
					sum2 += arrayC[j][i];/* inner-outer */
				}
			}
		}
		long endB = System.currentTimeMillis();
		System.out.println("inner-outer遍历结果:" + sum2 + ", 耗时：" + (endB - startB) + "ms");
	}

	public static void main(String[] args) {
		loopArray();

		loopArray2();
	}

}
