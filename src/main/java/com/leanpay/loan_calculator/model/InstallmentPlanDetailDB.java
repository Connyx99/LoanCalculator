package com.leanpay.loan_calculator.model;

import jakarta.persistence.*;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "plan_details", schema = "loan_calculator")
public class InstallmentPlanDetailDB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_id")
    private Long detailId;

    @Column(name = "month_order")
    private Long monthOrder;

    @Column(name = "payment_amount")
    private Double paymentAmount;

    @Column(name = "principal_amount")
    private Double principalAmount;

    @Column(name = "interest_amount")
    private Double interestAmount;

    @Column(name = "balance_owned")
    private Double balanceOwned;

    @ManyToOne(targetEntity = InstallmentPlanDB.class, cascade = CascadeType.ALL)
    @JoinColumn(name = "plan_id")
    private InstallmentPlanDB plan;
}
