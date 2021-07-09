package helloworld;

public class Convert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 0xffab123
		// 268087587
		long val = 268087587;
		StringBuilder sb = new StringBuilder();
		while (val > 0) {
			long c = val & 0xf;
			char c1 = (char) (c > 9 ? 'a' + (c - 10) : '0' + c);

			val = val >> 4;
			sb.append(c1);
			System.out.print(c1);
		}
		
		
		System.out.println();
		
		
		System.out.println(sb.reverse());
		
	}

}
