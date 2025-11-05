package com.leanpay.loan_calculator.service;

import com.leanpay.loan_calculator.mapper.InstallmentPlanMapper;
import com.leanpay.loan_calculator.model.InstallmentPlanDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDTO;
import com.leanpay.loan_calculator.repository.InstallmentPlanDetailRepository;
import com.leanpay.loan_calculator.repository.InstallmentPlanRepository;
import com.leanpay.loan_calculator.util.Utilization;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;

@Service
public class LoanCalculatorService {

    private Logger logger = LoggerFactory.getLogger(LoanCalculatorService.class);

    private final Utilization util;
    private final InstallmentPlanRepository installmentPlanRepository;
    private final InstallmentPlanDetailRepository installmentPlanDetailRepository;
    private final InstallmentPlanMapper installmentPlanMapper;

    @Autowired
    public LoanCalculatorService(Utilization util,
                                 InstallmentPlanRepository installmentPlanRepository,
                                 InstallmentPlanDetailRepository installmentPlanDetailRepository,
                                 InstallmentPlanMapper installmentPlanMapper) {
        this.util = util;
        this.installmentPlanRepository = installmentPlanRepository;
        this.installmentPlanDetailRepository = installmentPlanDetailRepository;
        this.installmentPlanMapper = installmentPlanMapper;
    }

    @Transactional
    public List<InstallmentPlanDetailDTO> calculateMonthlyPayment(@RequestParam Double loanAmount,
                                                                  @RequestParam Double annualInterestRate,
                                                                  @RequestParam Integer numberOfMonths){

        //First try to find certain installment plan
        Optional<InstallmentPlanDB> optPlan = installmentPlanRepository.findByLoanAmountAndAnnualInterestRateAndNumberMonths(
                        loanAmount, annualInterestRate, numberOfMonths);

        if(optPlan.isPresent()){
            return installmentPlanMapper.mapDetailsToDTO(installmentPlanDetailRepository.findByPlanId(optPlan.get().getId()));
        }

        //If there is no such plan, create one
        Double result;
        Double monthlyInterestRate = annualInterestRate / 100 / 12;

        result = (loanAmount * monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numberOfMonths)) /
                ((Math.pow(1 + monthlyInterestRate, numberOfMonths)) - 1);

        result = util.scaleDouble(result, 2);

        List<InstallmentPlanDetailDB> planDetails = new ArrayList<>();


        InstallmentPlanDB plan = new InstallmentPlanDB();
        plan.setLoanAmount(loanAmount);
        plan.setAnnualInterestRate(annualInterestRate);
        plan.setNumberMonths(numberOfMonths.doubleValue());
        InstallmentPlanDB savedPlan = installmentPlanRepository.save(plan);


        Double currentOwed = loanAmount;
        for(int i = 0; i < numberOfMonths; i++){
            Double currentInterest = util.scaleDouble(currentOwed * monthlyInterestRate, 2);
            Double currentPrincipal = util.scaleDouble(result - currentInterest, 2);
            currentOwed -= util.scaleDouble(currentPrincipal, 2);

            //Edge case
            if(currentOwed < 0){
                result += currentOwed;
                currentOwed = 0d;
            }

            InstallmentPlanDetailDB newDetail = new InstallmentPlanDetailDB();
            newDetail.setPlan(savedPlan);
            newDetail.setMonthOrder((long)i + 1);
            newDetail.setPaymentAmount(util.scaleDouble(result, 2));
            newDetail.setPrincipalAmount(util.scaleDouble(currentPrincipal, 2));
            newDetail.setInterestAmount(util.scaleDouble(currentInterest, 2));
            newDetail.setBalanceOwned(util.scaleDouble(currentOwed, 2));
            planDetails.add(newDetail);
        }

        try {
            plan.setDetails(planDetails);
            installmentPlanRepository.save(plan);

            if(!planDetails.isEmpty()){
                return installmentPlanMapper.mapDetailsToDTO(planDetails);
            } else
                throw new RuntimeException("Error happened while saving details.");
        } catch (Exception e){
            logger.error(e.getLocalizedMessage());
        }

        return null;
    }
}
