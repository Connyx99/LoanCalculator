package com.leanpay.loan_calculator.unit;

import com.leanpay.loan_calculator.mapper.InstallmentPlanMapper;
import com.leanpay.loan_calculator.model.InstallmentPlanDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDB;
import com.leanpay.loan_calculator.model.InstallmentPlanDetailDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MapperUnitTests 
{
    @InjectMocks
    private InstallmentPlanMapper installmentPlanMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void mapToDto(){
        List<InstallmentPlanDetailDB> detailListDBs = new ArrayList<>();
        InstallmentPlanDetailDB detailDB = new InstallmentPlanDetailDB();
        detailDB.setDetailId(1L);
        detailDB.setPrincipalAmount(1000d);
        detailDB.setInterestAmount(500d);

        InstallmentPlanDB mockPlan = new InstallmentPlanDB();
        mockPlan.setId(1L);
        detailDB.setPlan(mockPlan);
        detailListDBs.add(detailDB);

        List<InstallmentPlanDetailDTO> detailDTOs = installmentPlanMapper.mapDetailsToDTO(detailListDBs);

        assertEquals(detailDB.getInterestAmount(), detailDTOs.get(0).getInterestAmount());
    }
}
