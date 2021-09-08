package techstudy.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Rule;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.github.dreamhead.moco.junit.*;
import com.github.dreamhead.moco.resource.Content;
import com.github.dreamhead.moco.*;
//extends AbstractMocoStandaloneTest
public class MocoJunitJsonRestRunnerTest {
	  @Rule
	  public MocoJunitRunner runner = MocoJunitRunner.jsonRestRunner(3069, Moco.pathResource("techstudy/web/foo.json"));

		@Test
		void getTest2() {
			
			RestTemplate rest = new RestTemplate();
			ResponseEntity<String> ret= rest.getForEntity("http://127.0.0.1:3069/test", String.class);
			assertEquals("success！", ret.getBody());
		}

}
