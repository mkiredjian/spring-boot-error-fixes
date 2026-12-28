package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.BeanCurrentlyInCreationException;
import org.springframework.boot.SpringApplication;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CircularDependencyTest {

    @Test
    void applicationFailsToStart() {
        assertThatThrownBy(() -> SpringApplication.run(DemoApplication.class, "--server.port=0"))
                .hasRootCauseInstanceOf(BeanCurrentlyInCreationException.class);
    }

    // The setting everyone tries first. It cannot help constructor injection.
    @Test
    void allowCircularReferencesDoesNotHelp() {
        assertThatThrownBy(() -> SpringApplication.run(DemoApplication.class,
                "--server.port=0", "--spring.main.allow-circular-references=true"))
                .hasRootCauseInstanceOf(BeanCurrentlyInCreationException.class);
    }
}
