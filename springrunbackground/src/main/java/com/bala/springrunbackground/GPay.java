package com.bala.springrunbackground;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "pay.service",havingValue = "gpay")
public class GPay implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Gpay Method");
    }
}
