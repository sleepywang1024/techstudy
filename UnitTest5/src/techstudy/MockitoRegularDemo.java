package techstudy;

import java.util.ArrayList;
import java.util.*;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.mockito.InOrder;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

//https://www.iteye.com/blog/liuzhijun-1512780
@TestMethodOrder(MethodOrderer.Alphanumeric.class)
class MockitoRegularDemo {

	@Test
	public void simple_mock_default_return_isnull() {
		LinkedList list = mock(LinkedList.class);
		assertEquals(0, list.size());
		assertNull(list.clone());
	}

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

		// when(list.get(1)).thenThrow(new RuntimeException("test excpetion"));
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
	public void simple_mock_doCallRealMethod() {
		LinkedList<String> list = mock(LinkedList.class);

		doCallRealMethod().when(list).add("hello");
		doCallRealMethod().when(list).size();
		list.add("hello");
		assertEquals(1, list.size());
		list.add("world");
		assertEquals(1, list.size());
		
		verify(list, times(1)).add("hello");
		verify(list, times(2)).add(any());
	}

	@Test
	public void multiple_call_doNothing_doThrow_for_void() {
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
	public void multiple_call_when_thenReturn_varargs() {

		List<String> list = mock(List.class);

		// 可变数量参数
		when(list.get(0)).thenReturn("hello", "world");

		// 依调用次序返回结果
		String result = list.get(0) + list.get(0);

		verify(list, times(2)).get(anyInt());

		assertEquals("helloworld", result);

		// 迭代耗尽后，最后一个结果获胜
		assertEquals("world", list.get(0));
	}

	@Test
	public void multiple_call_when_thenReturn_thenReturn() {
		List<String> list = mock(List.class);

		// 流式接口
		when(list.get(anyInt())).thenReturn("hello").thenReturn("world");

		String result = list.get(0) + list.get(1);

		verify(list, times(2)).get(anyInt());

		assertEquals("helloworld", result);
	}

	@Test
	public void argument_match_any_primitive() {

		Map<Integer, String> map = mock(Map.class);

		// 匹配和数值只能二选一，stubing和verify阶段均如此
		when(map.put(anyInt(), anyString())).thenReturn("hello");// anyString()替换成"world"就会报错

		assertEquals("hello", map.put(1, "world"));

		verify(map).put(eq(1), eq("world")); // eq("world")替换成"world"也会报错
	}

	@Test
	public void argument_match_eq_primitive() {

		Map<Integer, String> map = mock(Map.class);
		when(map.put(eq(1), eq("world"))).thenReturn("hello");

		assertEquals("hello", map.put(1, "world"));

		verify(map).put(1, "world");
	}

	@Test
	public void argument_match_any_or_eq_type() {

		Map<Integer, MockitoRegularDemo> map = mock(Map.class);

		MockitoRegularDemo any = new MockitoRegularDemo();
		when(map.put(eq(1), any())).thenReturn(any);

		MockitoRegularDemo other = new MockitoRegularDemo();
		assertEquals(any, map.put(1, other));

		verify(map).put(eq(1), eq(other));
		verify(map).put(eq(1), any());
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

	@Test
	public void verify_relative_call_order() {
		List<String> mockedList = mock(List.class);
		mockedList.add("first");
		mockedList.add("second");
		mockedList.add("third");
		InOrder inOrder = inOrder(mockedList);

		inOrder.verify(mockedList).add("first");
//		inOrder.verify(mockedList).add("second");
		inOrder.verify(mockedList).add("third");

	}

	@Test
	public void verify_relative_call_order_of_many_mocked() {
		// B. Multiple mocks that must be used in a particular order
		// B .验证多个mock对象的函数执行顺序
		List firstMock = mock(List.class);
		List secondMock = mock(List.class);

		// using mocks
		firstMock.add("was called first");
		secondMock.add("was called second");

		// create inOrder object passing any mocks that need to be verified in order
		// 为这两个Mock对象创建inOrder对象
		InOrder inOrder = inOrder(firstMock, secondMock);

		// following will make sure that firstMock was called before secondMock
		// 验证它们的执行顺序
		inOrder.verify(firstMock).add("was called first");
		inOrder.verify(secondMock).add("was called second");
	}

	@Test
	public void sample_verifyNoMoreInteractions() {
		List<String> mockedList = mock(List.class);

		mockedList.add("one");
//		mockedList.add("two");

		verify(mockedList).add("one");
		verifyNoMoreInteractions(mockedList);
	}

}
