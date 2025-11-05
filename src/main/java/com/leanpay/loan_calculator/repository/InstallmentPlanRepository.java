package com.leanpay.loan_calculator.repository;

import com.leanpay.loan_calculator.model.InstallmentPlanDB;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InstallmentPlanRepository extends CrudRepository<InstallmentPlanDB, Long> {

    Optional<InstallmentPlanDB> findByLoanAmountAndAnnualInterestRateAndNumberMonths(Double loanAmount, Double annualInterestRate, Integer numberMonths);
}
