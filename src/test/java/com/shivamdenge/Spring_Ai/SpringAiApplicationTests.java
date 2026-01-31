package com.shivamdenge.Spring_Ai;

import com.shivamdenge.Spring_Ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiApplicationTests {

	@Autowired
	private  AiService aiService;

	@Test
	void contextLoads() {
	}

//	@Test
//	void testGetJoke(){
//
//		var joke = aiService.getJoke("DOG");
//		System.out.println(joke);
//	}
//
//	@Test
//	void testEmbeddingModel(){
//		var embed = aiService.getEmbedding("Hello , From Shivam");
//		System.out.println(embed.length);
//
//		for(float e : embed){
//			System.out.print(e);
//		}
//	}

//	@Test
//	void testVectorStore(){
//		aiService.ingestDataTOVectorStore();
//	}

	@Test
	void testSimilaritySearch(){
//		var search = aiService.similaritySearch("Space movie");
//		System.out.print(search);

		var res = aiService.similaritySearch2("movies of different genre");
		for(var doc: res) {
			System.out.println(doc);
		}
	}


}
