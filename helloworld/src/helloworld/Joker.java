package helloworld;

import java.util.HashMap;
import java.util.Scanner;

public class Joker {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			String input = sc.nextLine();

			if (input.isEmpty())
				break;

			deal(input);
		}
		System.out.println("exit!");
		sc.close();
	}

	public static void deal(String input) {
		String[] list = input.split("-");
		Group a = new Group(list[0]), b = new Group(list[1]);

		if (a.type.equals(b.type)) {
			if (a.value < b.value)
				System.out.println(b.group);
			else
				System.out.println(a.group);

		}

		else if (a.type.equals(GroupType.TwoKing)) {
			System.out.println(a.group);
		} else if (b.type.equals(GroupType.TwoKing)) {
			System.out.println(b.group);
		} else if (a.type.equals(GroupType.SameFour) && !b.type.equals(GroupType.TwoKing)) {
			System.out.println(a.group);
		} else if (b.type.equals(GroupType.SameFour) && !a.type.equals(GroupType.TwoKing)) {
			System.out.println(b.group);
		} else
			System.out.println("ERROR");

	}

	public static enum GroupType {
		SameOne, SameTwo, SameThree, SeqFive, SameFour, TwoKing, ErrorType;

		public static GroupType[] list = { SameOne, SameTwo, SameThree, SameFour, SeqFive, TwoKing, ErrorType };
	}

	public static HashMap<String, Integer> valueMap = new HashMap<String, Integer>();
	static {
		for (int i = 3; i <= 9; i++) {
			char c = (char) ('0' + i);
			valueMap.put(Character.toString(c), i);
		}
		valueMap.put("10", 10);
		valueMap.put("J", 11);
		valueMap.put("Q", 12);
		valueMap.put("K", 13);
		valueMap.put("A", 14);
		valueMap.put("2", 15);
		valueMap.put("joker", 16);
		valueMap.put("JOKER", 17);
	}

	public static class Group {
		String group;
		GroupType type;
		int value;

		Group(String arg) {
			group = arg;

			String[] list = arg.split(" ");

			// ignore the error input;
			if (list.length == 1)
				type = GroupType.SameOne;
			else if (list.length == 2) {
				if (list[0].toLowerCase().equals("joker"))
					type = GroupType.TwoKing;
				else
					type = GroupType.SameTwo;
			} else if (list.length == 3)
				type = GroupType.SameThree;
			else if (list.length == 4)
				type = GroupType.SameFour;
			else if (list.length == 5)
				type = GroupType.SeqFive;
			else
				System.out.println("Error");

			value = valueMap.get(list[0]);
		}
	}
}
