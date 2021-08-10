package techstudy;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

//https://www.iteye.com/blog/liuzhijun-1512780
@TestMethodOrder(MethodOrderer.Alphanumeric.class)
class MockitoRegularDemo {
	@Test
	public void simple_mock_when_thenReturn() {
		// 创建mock对象，参数可以是类，也可以是接口
		List<String> list = mock(List.class);

		// 设置方法的预期返回值
		when(list.get(0)).thenReturn("helloworld");

		assertEquals("helloworld", list.get(0));

		// 验证方法调用(是否调用了get(0))
		verify(list).get(0);
	}

	@Test
	public void simple_mock_doReturn_when() {
		List<String> list = mock(List.class);
		
		doReturn("secondhello").when(list).get(1);
		
		assertEquals("secondhello", list.get(1));
		
		verify(list).get(1);
	}

	@Test
	public void simple_mock_throw_exception() {
		List<String> list = mock(List.class);

		//when(list.get(1)).thenThrow(new RuntimeException("test excpetion"));
		when(list.get(1)).thenThrow(RuntimeException.class);

		assertThrows(RuntimeException.class, () -> {
			list.get(1);
		});

		verify(list).get(1);
	}
	
	@Test
	public void simple_mock_void_method() {
		List<String> list = mock(List.class);

		doThrow(new RuntimeException("void exception")).when(list).clear();
		
		assertThrows(RuntimeException.class, () -> {
			list.clear();
		});

		verify(list, times(1)).clear();
	}
	


	@Test
	public void multiple_call_doReturn_for_void() {
		List<String> list = mock(List.class);

		// 指定连续两次调用的返回doNothing().doThrow(
		doNothing().doThrow(new RuntimeException("void exception")).when(list).clear();
		list.clear();

		assertThrows(RuntimeException.class, () -> {
			list.clear();
		});

		verify(list, times(2)).clear();

	}

	@Test
	public void multiple_call_when_thenReturn() {

		List<String> list = mock(List.class);

		//可变数量参数
		when(list.get(0)).thenReturn("hello", "world");

		String result = list.get(0) + list.get(0);

		verify(list, times(2)).get(anyInt());

		assertEquals("helloworld", result);
	}
	
	@Test
	public void multiple_call_when_thenReturn2() {
		List<String> list = mock(List.class);
		
		//流式接口
		when(list.get(anyInt())).thenReturn("hello").thenReturn("world");

		String result = list.get(0) + list.get(1);

		verify(list, times(2)).get(anyInt());

		assertEquals("helloworld", result);
	}

	@Test
	public void argument_match_anyThing() {

		Map<Integer, String> map = mock(Map.class);
		
		//匹配和数值只能二选一，stubing和verify阶段均如此
		when(map.put(anyInt(), anyString())).thenReturn("hello");// anyString()替换成"world"就会报错

		assertEquals("hello", map.put(1, "world"));

		verify(map).put(eq(1), eq("world")); // eq("world")替换成"world"也会报错
	}
	
	@Test
	public void argument_match_anyThing2() {

		Map<Integer, String> map = mock(Map.class);
		when(map.put(eq(1), eq("world"))).thenReturn("hello");

		assertEquals("hello", map.put(1, "world"));

		verify(map).put(1, "world"); 
	}

	@Test
	public void verifyInvocateTimes() {

		List<String> mockedList = mock(List.class);
		// using mock
		mockedList.add("once");
		mockedList.add("twice");
		mockedList.add("twice");

		mockedList.add("three times");
		mockedList.add("three times");
		mockedList.add("three times");

		/**
		 * 基本的验证方法 verify方法验证mock对象是否有没有调用mockedList.add("once")方法
		 * 不关心其是否有返回值，如果没有调用测试失败。
		 */
		verify(mockedList).add("once");
		verify(mockedList, times(1)).add("once");// 默认调用一次,times(1)可以省略

		verify(mockedList, times(2)).add("twice");
		verify(mockedList, times(3)).add("three times");

		// never()等同于time(0),一次也没有调用
		verify(mockedList, times(0)).add("never happened");

		// atLeastOnece/atLeast()/atMost()
		verify(mockedList, atLeastOnce()).add("three times");
		verify(mockedList, atLeast(2)).add("twice");
		verify(mockedList, atMost(5)).add("three times");

	}

}
