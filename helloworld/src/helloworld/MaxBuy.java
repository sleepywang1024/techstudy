package helloworld;

import java.util.HashSet;
import java.util.Set;

public class MaxBuy {

//	https://www.cnblogs.com/guodao/p/9702505.html

	public static int[] price = { 100, 400, 300, 400, 500 };
	public static int[] weight = { 2, 5, 5, 3, 2 };
	public static int[] attached = { 0, 1, 1, 0, 0 };
	public static int totalmoney = 1000;

	public static int[] value = { 200, 2000, 1500, 1200, 1000 };

	public static void main(String[] args) {

		int ret = AnyMaxBuy(0, totalmoney);
		System.out.println("AnyMaxBuy is :" + ret);

		int ret2 = matricBuy();

//		assert ret == ret2;
		System.out.println("matricBuy is :" + ret2);
		HashSet<Integer> set = new HashSet<Integer>();
		int r = bindedBuyOK(0, totalmoney, set);
		System.out.println("bindedBuyOK  is :" + r + print(set));

		buyinTwoPhase();
		
		set = new HashSet<Integer>();
		bindedBuyInSeq(0, totalmoney, set);
		System.out.println("bindedBuyInSeq  is :" + r + print(set));

	}

	public static String print(Set<Integer> set) {
		StringBuilder sb = new StringBuilder();

		for (Integer i : set) {
			sb.append(" ");
			sb.append(i);
		}
		return sb.toString();
	}

	public static int bindedBuyOK(int index, int money, Set<Integer> set) {
		if (index >= price.length)
			return 0;

		if (price[index] > money) {
			int r = bindedBuyOK(index + 1, money, set);
			return checked(set) ? r : 0;
		}

		int yes, no, bigger;
		Set<Integer> yesset, noset, biggerset;

		yesset = new HashSet<Integer>();
		yesset.addAll(set);// 必须把上下文传递下去
		yesset.add(index);
		yes = bindedBuyOK(index + 1, money - price[index], yesset);
		yes = yes + price[index] * weight[index];

		bigger = 0;
		biggerset = null;
		if (checked(yesset)) {
			bigger = yes;
			biggerset = yesset;
		}

		noset = new HashSet<Integer>();
		noset.addAll(set);
		no = bindedBuyOK(index + 1, money, noset);

		if (checked(noset) && no > bigger) {
			bigger = no;
			biggerset = noset;
		}

		if (biggerset != null)
			set.addAll(biggerset);

		return bigger;
	}

	public static int bindedBuyInSeq(int index, int money, Set<Integer> set) {
		if (index >= price.length)
			return 0;

		if (price[index] > money) {
			return bindedBuyInSeq(index + 1, money, set);
		}

		int yes, no, bigger;
		Set<Integer> yesset, noset, biggerset;

		bigger = 0;
		biggerset = null;
		if (attached[index] == 0 || set.contains(attached[index] - 1)) {
			yesset = new HashSet<Integer>();
			yesset.addAll(set);// 必须把上下文传递下去
			yesset.add(index);
			yes = bindedBuyInSeq(index + 1, money - price[index], yesset);
			yes = yes + price[index] * weight[index];
			
			bigger = yes;
			biggerset = yesset;
		}

		noset = new HashSet<Integer>();
		noset.addAll(set);
		no = bindedBuyInSeq(index + 1, money, noset);

		if (no > bigger) {
			bigger = no;
			biggerset = noset;
		}

		if (biggerset != null)
			set.addAll(biggerset);

		return bigger;
	}

	public static int maxValue = 0;
	public static Set<Integer> maxValueSet = new HashSet<Integer>();

	public static void buyinTwoPhase() {
		maxValue = 0;
		maxValueSet = new HashSet<Integer>();
		Set<Integer> set;
		set = new HashSet<Integer>();
		buyinTwoPhase(0, totalmoney, set);
		System.out.println("buyinTwoPhase is " + maxValue + print(maxValueSet));

	}

	public static void buyinTwoPhase(int index, int money, Set<Integer> set) {
		if (index >= price.length) {
			if (checked(set)) {
				int sum = 0;
				for (Integer i : set) {
					sum += price[i] * weight[i];
				}
				if (sum > maxValue) {
					maxValue = sum;
					maxValueSet = set;
				}
			}
			return;
		}

		if (price[index] > money) {
			buyinTwoPhase(index + 1, money, set);
			return;
		}

		/*
		 * 递归的本质是一种逻辑遍历，并且要尝试完所有可能的路径，为了避免路径之间上下文冲突，上下文的保存非常关键。
		 * 一旦涉及到遍历不同步骤之间的约束检查，就会变得非常麻烦（上下文默认是保留在Stack中，但只能访问当前，没法访问历史）
		 * 识别出哪些是真正的递归变量（递归上下文），是保持在堆栈还是别的地方，是一个递归程序的核心。 此程序由于要检查
		 * 不同物品之间的从属关系，所以需要一个SET记录递归历史集合(别的程序可能是路径)
		 * 
		 */
		Set<Integer> yesset, noset;

		yesset = new HashSet<Integer>();
		yesset.addAll(set);
		yesset.add(index);
		buyinTwoPhase(index + 1, money - price[index], yesset);

		noset = new HashSet<Integer>();
		noset.addAll(set);
		buyinTwoPhase(index + 1, money, noset);
	}

	public static boolean checked(Set<Integer> st1, Set<Integer> st2) {
		Set<Integer> set = new HashSet<Integer>();
		set.addAll(st1);
		set.addAll(st2);
		return checked(set);
	}

	public static boolean checked(Set<Integer> set) {
		for (Integer in : set) {
			if (attached[in] > 0 && !set.contains(attached[in] - 1)) {
				return false;
			}
		}

		return true;
	}

	public static int AnyMaxBuy(int index, int money) {
		if (index >= price.length)
			return 0;

		if (price[index] > money)
			return AnyMaxBuy(index + 1, money);

		// 控制【附件】约束还是有问题

		// if (price[index] + (attached[index] > 0 ? price[attached[index] - 1] : 0) >
		// money)
		// return buy2(index + 1, money);

		int yes = AnyMaxBuy(index + 1, money - price[index]);

		int no = AnyMaxBuy(index + 1, money);

		return yes + price[index] * weight[index] > no ? yes + price[index] * weight[index] : no;
	}

	/*
	 * 检查物品绑定关系的逻辑，肯定不正确。
	 */
	public static int matricBuy() {
		int[][] value = new int[price.length + 1][totalmoney + 1];
		for (int i = 0; i < value.length * value[0].length; i++) {
			value[i / value[0].length][i % value[0].length] = 0;
		}

		for (int m = 1; m < value[0].length; m++) {
			for (int p = 1; p < value.length; p++) {
				if (attached[p - 1] == 0) {// 不是附件
					if (price[p - 1] > m) {
						value[p][m] = value[p - 1][m];
					} else {
						int t1 = price[p - 1] * weight[p - 1] + value[p - 1][m - price[p - 1]];

						value[p][m] = t1 > value[p - 1][m] ? t1 : value[p - 1][m];
					}
				} else {

					if (price[p - 1] + price[attached[p - 1] - 1] > m) {
						value[p][m] = value[p - 1][m];
					} else {
						int t1 = price[p - 1] * weight[p - 1] + price[attached[p - 1] - 1]  * weight[attached[p - 1] - 1]

								+ value[p - 1][m - price[p - 1] - price[attached[p - 1] - 1]];

						value[p][m] = t1 > value[p - 1][m] ? t1 : value[p - 1][m];
					}

				}
			}

		}

		return value[value.length - 1][value[0].length - 1];
	}

}
