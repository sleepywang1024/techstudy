package techstudy.web;

import org.mockserver.integration.ClientAndServer;
import org.mockserver.model.Cookie;

import static org.mockserver.model.HttpRequest.request;
import static org.mockserver.model.HttpResponse.response;
import static org.mockserver.model.Parameter.param;

import java.io.IOException;

public class MockServerMain {

	public static void main(String[] args) throws Throwable {
		ClientAndServer server = new ClientAndServer(10801);
		server.when(request().withMethod("GET").withPath("/test").withQueryStringParameters(param("p", "1")))
				.respond(response().withCookie(new Cookie("cKey", "cValue")).withBody("test1"));

		server.when(request().withMethod("GET").withPath("/test").withQueryStringParameters(param("p", "2")))
				.respond(response().withBody("test2"));

		System.in.read();
	}
}
