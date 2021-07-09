package helloworld;

public class CutInString {

	/*
	 * 1、若输入abc、2，则输出ab、ac、bc
	 * 
	 * 2、若输入abcd、3，则输出abc、abd、acd、bcd
	 * https://blog.csdn.net/qq_21908817/article/details/74612877
	 */
	public static void main(String[] args) {
		cut("abc", 2);
		cut("abcd", 3);
		cut("abcdefghijk", 4);
		System.out.println("exit");
	}

	public static void cut(String list, int length) {
		StringBuilder sb = new StringBuilder();
		cut(list.toCharArray(), 0, length, sb);
		System.out.println();
	}

	public static boolean cut(char[] list, int index, int length, StringBuilder sb) {
		if (length <= 0) {
			System.out.print(sb.toString() + " ");
			return true;
		}

		if (index + length > list.length) {
			return false;
		}

		char c = list[index];
		sb.append(c);
		cut(list, index + 1, length - 1, sb);
		sb.deleteCharAt(sb.length() - 1);

		cut(list, index + 1, length, sb);

		return true;

	}

}
