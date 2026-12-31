package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// No @Transactional on this test class: it would start a transaction itself and hide the bug.
@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class PaymentTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    JdbcTemplate jdbc;

    @BeforeEach
    void resetBalances() {
        jdbc.update("update account set balance = case id when 1 then 1000 else 0 end");
    }

    @Test
    void moneyDisappearsBecauseNothingRollsBack(CapturedOutput output) throws Exception {
        mockMvc.perform(post("/pay?from=1&to=99&amount=100")).andExpect(status().isNotFound());

        assertThat(output).contains("Transaction active? false");
        assertThat(balance(1)).isEqualTo(900);
    }

    @Test
    void successfulPaymentMovesTheMoney() throws Exception {
        mockMvc.perform(post("/pay?from=1&to=2&amount=100")).andExpect(status().isOk());

        assertThat(balance(1)).isEqualTo(900);
        assertThat(balance(2)).isEqualTo(100);
    }

    private int balance(long id) {
        return jdbc.queryForObject("select balance from account where id = ?", Integer.class, id);
    }
}
