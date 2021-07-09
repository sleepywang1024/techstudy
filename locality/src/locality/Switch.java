package locality;

import java.util.Arrays;
import java.util.Random;

public class Switch {

	private static void loopSortArrayUnsortBranch() {
		// Generate data
		int arraySize = 32768;
		int data[] = new int[arraySize];

		Random rnd = new Random(0);
		for (int c = 0; c < arraySize; ++c) {
			data[c] = rnd.nextInt() % 256;
		}

		System.out.println("unsorted array elapsed:" + sum(data));

		Arrays.sort(data);
		System.out.println("sorted array elapsed:" + sum(data));
	}
	
	public static double sum(int[] data)
	{
		long start = System.nanoTime();
		long sum = 0;
		for (int i = 0; i < 100000; ++i) {
			// Primary loop
			for (int c = 0; c < data.length; ++c) {
				if (data[c] >= 128) {
					sum += data[c];
				}
			}
		}
		System.out.println("sum = " + sum);
		return (System.nanoTime() - start) / 1000000000.0;
	}

	

	public static void main(String[] args) {

		loopSortArrayUnsortBranch();

		System.out.println("exit!");

	}

}
