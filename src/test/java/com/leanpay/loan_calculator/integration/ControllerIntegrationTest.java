package com.leanpay.loan_calculator.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.CoreMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    public void insertNewPlan() throws Exception{

        mockMvc.perform(post("/calculate-plan")
                .queryParam("loanAmount", "1000")
                .queryParam("annualInterestRate", "5")
                .queryParam("numberOfMonths", "10"))
                .andExpect(status().is(HttpStatus.CREATED.value()))
                .andExpect(jsonPath("$.[0].detailId", is(1)))
                .andExpect(jsonPath("$.[0].planId", is(1)))
                .andExpect(jsonPath("$.[0].monthOrder", is(1)))
                .andExpect(jsonPath("$.[0].paymentAmount", is(102.31)))
                .andExpect(jsonPath("$.[0].principalAmount", is(98.14)))
                .andExpect(jsonPath("$.[0].interestAmount", is(4.17)))
                .andExpect(jsonPath("$.[0].balanceOwned", is(901.86)));
    }
}
