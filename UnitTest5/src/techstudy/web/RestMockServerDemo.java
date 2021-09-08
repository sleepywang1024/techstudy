package techstudy.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockserver.model.HttpRequest.request;
import static org.mockserver.model.HttpResponse.response;
import static org.mockserver.model.Parameter.param;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockserver.integration.ClientAndServer;
import org.mockserver.model.Cookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class RestMockServerDemo {
	static ClientAndServer server ;
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		server = new ClientAndServer(10801);
		server.when(request().withMethod("GET").withPath("/test").withQueryStringParameters(param("p", "1")))
				.respond(response().withCookie(new Cookie("cKey", "cValue")).withBody("test1"));

		server.when(request().withMethod("GET").withPath("/test").withQueryStringParameters(param("p", "2")))
				.respond(response().withBody("test2"));

	}
	
	@Test
	void getTest() {
		RestTemplate rest = new RestTemplate();
		ResponseEntity<String> ret= rest.getForEntity("http://localhost:10801/test?p=1", String.class);
		assertEquals("test1", ret.getBody());
	}
	@Test
	void getTest2() {
		RestTemplate rest = new RestTemplate();
		ResponseEntity<String> ret= rest.getForEntity("http://localhost:10801/test?p=2", String.class);
		assertEquals("test2", ret.getBody());
	}


	@AfterAll
	static void tearDownAfterClass() throws Exception {
		server.close();
	}


}
