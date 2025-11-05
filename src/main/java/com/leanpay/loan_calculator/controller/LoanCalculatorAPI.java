package com.leanpay.loan_calculator.controller;

import com.leanpay.loan_calculator.model.InstallmentPlanDetailDTO;
import com.leanpay.loan_calculator.service.LoanCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class LoanCalculatorAPI {

    private final LoanCalculatorService loanCalculatorService;

    @Autowired
    public LoanCalculatorAPI(LoanCalculatorService loanCalculatorService) {
        this.loanCalculatorService = loanCalculatorService;
    }

    @PostMapping(value = "/calculate-plan")
    public ResponseEntity<List<InstallmentPlanDetailDTO>> calculateMonthlyPayment(@RequestParam Double loanAmount,
                                                                                  @RequestParam Double annualInterestRate,
                                                                                  @RequestParam Integer numberOfMonths){

        return new ResponseEntity<>(loanCalculatorService.calculateMonthlyPayment(loanAmount, annualInterestRate, numberOfMonths), HttpStatus.CREATED);
    }
}
