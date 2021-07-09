package helloworld;

public class Diff {

	public static void main(String[] args) {
		assert dif("abcd", "abc") == 3;
		assert dif("abcd", "bcd") == 3;
		assert dif("abcd", "abd") == 3;
		assert dif("abcd", "acd") == 3;
		assert dif("abcd", "bc") == 2;
		assert dif("abcdefghijklmn", "cdefklmnxyzn") == 8;

		assert dif("abcdefghijklmn", "abcdefxxijklmn") == 12;

	}

	public static int dif(String s1, String s2) {
		StringBuilder sba = new StringBuilder();
		StringBuilder sbb = new StringBuilder();
		int ct = dif(s1.toCharArray(), s2.toCharArray(), 0, 0, sba, sbb);
		System.out.println(s1 + " " + s2 + " " + ct + " " + sba.toString() + " " + sbb.toString());
		return ct;
	}

	public static int dif(char[] a, char[] b, int ia, int ib, StringBuilder sba, StringBuilder sbb) {
		if (ia >= a.length) {
			while (ib < b.length) {
				sba.append("-");
				sbb.append("+");
				ib++;
			}

			return 0;
		}
		if (ib >= b.length) {
			while (ia < a.length) {
				sba.append("+");
				sbb.append("-");
				ia++;
			}

			return 0;
		}

		/*
		 * if (ia >= a.length || ib >= b.length) { return 0; }
		 */
		if (a[ia] == b[ib]) {

			sba.append(a[ia]);
			sbb.append(b[ib]);
			int ct = dif(a, b, ia + 1, ib + 1, sba, sbb) + 1;
			return ct;
		}

		int c1, c2, cx;

		StringBuilder sb1a = new StringBuilder();
		StringBuilder sb1b = new StringBuilder();

		StringBuilder sb2a = new StringBuilder();
		StringBuilder sb2b = new StringBuilder();

		StringBuilder sbxa = new StringBuilder();
		StringBuilder sbxb = new StringBuilder();

		c1 = dif(a, b, ia + 1, ib, sb1a, sb1b);
		c2 = dif(a, b, ia, ib + 1, sb2a, sb2b);
		cx = dif(a, b, ia + 1, ib + 1, sbxa, sbxb);

		if (c1 > cx) {
			sba.append("+").append(sb1a.toString());
		} else if (c2 > cx) {
			sbb.append("+").append(sb2b.toString());
		} else {
			sba.append("*").append(sbxa.toString());
			sbb.append("*").append(sbxb.toString());
		}
/*
		if (c1 > c2) {
			sba.append("+").append(sb1a.toString());
			sbb.append("-").append(sb1b.toString());
		} else {
			sba.append("-").append(sb2a.toString());
			sbb.append("+").append(sb2b.toString());
		}
*/
		return c1 > c2 ? c1 : c2;
	}

}
