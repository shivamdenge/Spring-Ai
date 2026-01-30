package com.shivamdenge.Spring_Ai;

import com.shivamdenge.Spring_Ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@RequiredArgsConstructor
class SpringAiApplicationTests {

	@Autowired
	private final AiService aiService;
	@Test
	void contextLoads() {
	}

	@Test
	void testGetJoke(){

		var joke = aiService.getJoke("DOG");
		System.out.println(joke);
	}


}
