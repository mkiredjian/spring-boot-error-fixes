package com.example.demo;

import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@SpringBootTest
@AutoConfigureMockMvc
class AuthorControllerTest {

    @Autowired
    MockMvc mockMvc;

    // Proves the module is broken in exactly the way the video shows.
    @Test
    void failsWithLazyInitializationException() {
        assertThatThrownBy(() -> mockMvc.perform(get("/authors/1")))
                .hasRootCauseInstanceOf(LazyInitializationException.class)
                .rootCause()
                .hasMessageContaining("could not initialize proxy - no Session");
    }
}
