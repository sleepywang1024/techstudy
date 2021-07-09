package helloworld;

public class StringPlus {

	public static void main(String[] args) {
        String txt = "hello";
        long start = System.currentTimeMillis();

        for(int i = 0 ; i < 100000;i++)
        {
            txt += i;
        }
        
        System.out.println(System.currentTimeMillis()-start);

	}

}
