package com.leanpay.loan_calculator.unit;

import com.leanpay.loan_calculator.model.InstallmentPlanDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDB;
import com.leanpay.loan_calculator.repository.InstallmentPlanDetailRepository;
import com.leanpay.loan_calculator.repository.InstallmentPlanRepository;
import com.leanpay.loan_calculator.service.LoanCalculatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServiceUnitTests {

    @Mock
    private InstallmentPlanRepository installmentPlanRepository;

    @Mock
    private InstallmentPlanDetailRepository installmentPlanDetailRepository;

    @InjectMocks
    private LoanCalculatorService loanCalculatorService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void retrieveExistingPlan(){

        Double loanAmount = 1000d;
        Double annualInterestRate = 1d;
        Integer numberOfMonths = 10;

        InstallmentPlanDB mockedPlan = new InstallmentPlanDB();
        mockedPlan.setId(1L);
        mockedPlan.setLoanAmount(1000d);
        mockedPlan.setAnnualInterestRate(1d);
        mockedPlan.setNumberMonths(10d);

        InstallmentPlanDetailDB mockedDetail = new InstallmentPlanDetailDB();
        mockedDetail.setPlan(mockedPlan);
        mockedDetail.setPrincipalAmount(1000d);
        mockedDetail.setInterestAmount(50d);
        List<InstallmentPlanDetailDB> details = new ArrayList<>();
        details.add(mockedDetail);
        mockedPlan.setDetails(details);

        when(installmentPlanRepository.findByLoanAmountAndAnnualInterestRateAndNumberMonths(loanAmount, annualInterestRate, numberOfMonths))
                .thenReturn(Optional.of(mockedPlan));
        when(installmentPlanDetailRepository.findByPlanId(1L))
                .thenReturn(details);

        Optional<InstallmentPlanDB> result = installmentPlanRepository.findByLoanAmountAndAnnualInterestRateAndNumberMonths(loanAmount, annualInterestRate, numberOfMonths);
        List<InstallmentPlanDetailDB> resultDetails = installmentPlanDetailRepository.findByPlanId(result.get().getId());

        assertEquals(10d, result.get().getNumberMonths());
        assertEquals(50d, resultDetails.get(0).getInterestAmount());
    }

    @Test
    void insertNewPlan(){

        Double loanAmount = 1000d;
        Double annualInterestRate = 1d;
        Integer numberOfMonths = 10;

        InstallmentPlanDB mockedPlan = new InstallmentPlanDB();
        mockedPlan.setId(1L);
        mockedPlan.setLoanAmount(1000d);
        mockedPlan.setAnnualInterestRate(1d);
        mockedPlan.setNumberMonths(10d);

        when(installmentPlanRepository.findByLoanAmountAndAnnualInterestRateAndNumberMonths(loanAmount, annualInterestRate, numberOfMonths))
                .thenReturn(Optional.empty());
        when(installmentPlanRepository.save(any(InstallmentPlanDB.class)))
                .thenReturn(mockedPlan);

        Optional<InstallmentPlanDB> findResult = installmentPlanRepository.findByLoanAmountAndAnnualInterestRateAndNumberMonths(loanAmount, annualInterestRate, numberOfMonths);
        InstallmentPlanDB result = installmentPlanRepository.save(mockedPlan);

        assertEquals(Optional.empty(), findResult);
        assertEquals(1L, result.getId());
    }
}
