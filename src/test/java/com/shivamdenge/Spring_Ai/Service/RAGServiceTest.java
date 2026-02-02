package com.shivamdenge.Spring_Ai.Service;

import com.shivamdenge.Spring_Ai.service.RAGService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RAGServiceTest {

    @Autowired
    private RAGService ragService;

    @Test
    public void testAddPdf(){
        ragService.addPdfDataTOVectorDb();
    }

    @Test
    public void testRagService(){
        String res = ragService.askAI("Cant view the live class, what to do?");
        System.out.println(res);
    }

    @Test
    public void testAiWithAdvisor(){
        String res = ragService.askAiWithAdvisor("How to connect Discord ?","shivam12");
        System.out.println(res);
    }

}
