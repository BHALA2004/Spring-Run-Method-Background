package com.bala.springrunbackground;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "pay.service",havingValue = "razor")
public class RazorPay implements PaymentService{

    @Override
    public void pay() {
        System.out.println("Razor Pay");
    }
}
