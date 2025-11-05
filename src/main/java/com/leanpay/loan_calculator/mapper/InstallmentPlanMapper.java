package com.leanpay.loan_calculator.mapper;

import com.leanpay.loan_calculator.model.InstallmentPlanDetailDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDTO;
import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class InstallmentPlanMapper {

    public List<InstallmentPlanDetailDTO> mapDetailsToDTO(List<InstallmentPlanDetailDB> detailsDB){
        return detailsDB.stream().map(detail -> {
            InstallmentPlanDetailDTO dto = new InstallmentPlanDetailDTO();
                    dto.setDetailId(detail.getDetailId());
                    dto.setPlanId(detail.getPlan().getId());
                    dto.setMonthOrder(detail.getMonthOrder());
                    dto.setPaymentAmount(detail.getPaymentAmount());
                    dto.setPrincipalAmount(detail.getPrincipalAmount());
                    dto.setInterestAmount(detail.getInterestAmount());
                    dto.setBalanceOwned(detail.getBalanceOwned());

                    return dto;
        }).collect(Collectors.toList());
    }
}
