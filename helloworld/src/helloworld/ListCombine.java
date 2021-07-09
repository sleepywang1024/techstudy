package helloworld;

import java.util.*;

public class ListCombine {
	/*
	 * 3 
	 * 2,5,6,7,9,5,7 
	 * 1,7,4,3,4 
	 * 2,5,6,1,7,4,7,9,5,3,4,7
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int pace = Integer.valueOf(sc.nextLine().trim());

		ArrayList<LinkedList<Integer>> list = new ArrayList<LinkedList<Integer>>();

		while (true) {
			String str = sc.nextLine();
			if (str.isEmpty())
				break;

			LinkedList<Integer> intLine = new LinkedList<Integer>();
			for (String i : str.split(",")) {
				intLine.addLast(Integer.valueOf(i));
			}

			list.add(intLine);
		}

		LinkedList<Integer> intLine;
		while (true) {

			int count = 0;

			for (int i = 0; i < list.size(); i++) {

				intLine = list.get(i);

				int c3 = pace;
				while (c3 > 0 && intLine.size() > 0) {
					System.out.print(intLine.pollFirst() + ",");
					c3--;
					count++;
				}
			}

			if (count == 0)
				break;

		}
		System.out.println();
		System.out.println("end.");

		sc.close();
	}

}
