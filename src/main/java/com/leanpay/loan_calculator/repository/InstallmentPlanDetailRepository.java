package com.leanpay.loan_calculator.repository;

import com.leanpay.loan_calculator.model.InstallmentPlanDetailDB;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstallmentPlanDetailRepository extends CrudRepository<InstallmentPlanDetailDB, Long> {

    List<InstallmentPlanDetailDB> findByPlanId(Long planId);
}
