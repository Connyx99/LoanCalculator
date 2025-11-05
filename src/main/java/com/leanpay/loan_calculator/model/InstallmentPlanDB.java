package com.leanpay.loan_calculator.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "installment_plan", schema = "loan_calculator")
public class InstallmentPlanDB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "plan_id")
    private Long id;

    @Column(name = "loan_amount")
    private Double loanAmount;

    @Column(name = "annual_interest_rate")
    private Double annualInterestRate;

    @Column(name = "number_months")
    private Double numberMonths;

    @OneToMany(targetEntity = InstallmentPlanDetailDB.class, cascade = CascadeType.ALL, mappedBy = "plan")
    private List<InstallmentPlanDetailDB> details = new ArrayList<>();
}
