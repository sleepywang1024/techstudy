package techstudy.unittest.pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class SimplifyMethodCallDemo {
	int add(int x, int y) {
		return x + y;
	}

	int inc(int x) {
		return add(x, 1);
	}

	public static class UnitTest {

		@Test
		void standardUnitTest() {
			SimplifyMethodCallDemo spied = spy(SimplifyMethodCallDemo.class);

			// mock the subsidiary method
			doReturn(0).when(spied).add(3,1);
			
			int ret = spied.inc(3);
			
			//check the call with arguments of the subsidiary method
			verify(spied).add(3, 1);
			
			//check the test result of target method;
			assertEquals(0, ret);
		}
		
		@Test
		void interfaceTest() {
			SimplifyMethodCallDemo spied = spy(SimplifyMethodCallDemo.class);

			int ret = spied.inc(3);
			
			//check the call with arguments of the subsidiary method
//			verify(spied, times(1)).add(3,1);
			verify(spied).add(3, 1);

			//check the test result of target method;
			assertEquals(4, ret);

		}
		
	}
}
