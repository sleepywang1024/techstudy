package helloworld;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Circle3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("input here!");

		while (true) {
			String s1 = sc.nextLine();
			if (s1.isEmpty())
				break;

			int n = Integer.valueOf(s1);

			last(n > 999 ? 999 : n);
			test(n > 999 ? 999 : n);
		}
		sc.close();
		System.out.println("exit!");
	}

	static void test(int n) {

		List<Integer> list = new ArrayList<Integer>();
		for (int i = 0; i < n; i++) {
			list.add(i);
		}
		int i = 0;
		while (list.size() > 1) {
			i = (i + 2) % list.size();
			list.remove(i);
		}
		System.out.println(list.get(0));
	}

	static void last(int num) {

		Node node = new Node(0);
		Node index = node;

		// build a circle
		for (int i = 1; i < num; i++) {
			Node n = new Node(i);
			index.next = n;
			index = n;
		}
		index.next = node;

		// delete through the circle
		while (num > 1) {
			Node four;
			four = node.next.next.next;
			node.next.next = four;
			node = four;

			num--;
		}
		System.out.println("last is :" + node.value);
	}

	static void last1(int num) {

		Node node = new Node(0);
		Node index = node;

		// build a circle
		for (int i = 1; i < num; i++) {
			Node n = new Node(i);
			index.next = n;
			index = n;
		}
		index.next = node;

		// delete through the circle
		while (num > 1) {
			Node next;
			next = node.next.next; // to delete
			node.next = next.next;// delete node.next.next?? maybe next == node
			node = next.next;// move pointer

			num--;
		}
		System.out.println("last is :" + node.value);
	}

	static public class Node {
		Node next = null;
		int value;

		Node(int v) {
			value = v;
		}
	}

}
