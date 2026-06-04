package com.marve.simplespringaiproject;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.ai.openai.api-key=test-key-for-context-load",
        "spring.ai.openai.chat.options.model=gpt-4o-mini"
})
class SimpleSpringAiProjectApplicationTests {

    @Test
    void contextLoads() {
    }
}
