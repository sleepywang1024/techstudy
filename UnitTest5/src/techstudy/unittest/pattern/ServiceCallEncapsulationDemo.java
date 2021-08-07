package techstudy.unittest.pattern;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.*;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

class Database {

	public boolean isAvailable() {
		// TODO implement the access to the database
		return false;
	}

	public int getUniqueId() {
		return 42;
	}
}

public class ServiceCallEncapsulationDemo {

	private Database database;

	public ServiceCallEncapsulationDemo(Database database) {
		this.database = database;
	}

	public List query(String query) {
		if (database.isAvailable()) {
			// todo call database...
			return new LinkedList();
		}

		return null;
	}

	@Override
	public String toString() {
		return "Using database with id: " + String.valueOf(database.getUniqueId());
	}


	static public class UnitTesBySelf {

		Database databaseMock;
		ServiceCallEncapsulationDemo service;

		@BeforeEach
		void setUp() throws Exception {
			databaseMock = mock(Database.class);
			service = new ServiceCallEncapsulationDemo(databaseMock);
		}

		@Test
		public void test_when_database_available() {
			when(databaseMock.isAvailable()).thenReturn(true);

			List ret = service.query("* from t");

			assertNotNull(ret);
			verify(databaseMock, times(1)).isAvailable();
		}

		@Test
		public void test_when_database_not_available() {
			when(databaseMock.isAvailable()).thenReturn(false);

			List ret = service.query("* from t");

			assertNull(ret);
		}

		@Test
		public void ensureMockitoReturnsTheConfiguredValue() {
			// define return value for method getUniqueId()
			when(databaseMock.getUniqueId()).thenReturn(80).thenReturn(81);

			// use mock in test....
			assertEquals(service.toString(), "Using database with id: 80");
			assertEquals(service.toString(), "Using database with id: 81");
		}

	}
	
	@ExtendWith(MockitoExtension.class)
	static public class UnitTestAtMock {

		@Mock
		Database databaseMock;

		@Test
		public void checkMock() {
			assertNotNull(databaseMock);
		}

		@Test
		public void test_when_database_available() {
			when(databaseMock.isAvailable()).thenReturn(true);

			ServiceCallEncapsulationDemo service = new ServiceCallEncapsulationDemo(databaseMock);

			List ret = service.query("* from t");

			assertNotNull(ret);
			verify(databaseMock, times(1)).isAvailable();
		}

		@Test
		public void test_when_database_not_available() {
			when(databaseMock.isAvailable()).thenReturn(false);

			ServiceCallEncapsulationDemo service = new ServiceCallEncapsulationDemo(databaseMock);

			List ret = service.query("* from t");

			assertNull(ret);
		}
	}
}