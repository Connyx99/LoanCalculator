package com.leanpay.loan_calculator.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class InstallmentPlanDetailDTO {

    private Long detailId;

    private Long planId;

    private Long monthOrder;

    private Double paymentAmount;

    private Double principalAmount;

    private Double interestAmount;

    private Double balanceOwned;
}
