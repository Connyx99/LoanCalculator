package com.leanpay.loan_calculator.util;

import org.springframework.stereotype.Component;

@Component
public class Utilization {

    public Double scaleDouble(Double value, Integer scale){
        Double factor = Math.pow(10, scale);

        return Math.round(value * factor) / factor;
    }
}
