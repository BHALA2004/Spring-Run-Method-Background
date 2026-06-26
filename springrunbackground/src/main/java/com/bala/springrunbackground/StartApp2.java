package com.bala.springrunbackground;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StartApp2 implements CommandLineRunner {

    @Autowired
    PaymentService paymentService;

    @Override
    public void run(String... args) throws Exception {

        paymentService.pay();

    }
}
