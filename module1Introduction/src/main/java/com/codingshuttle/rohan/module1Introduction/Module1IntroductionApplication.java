package com.codingshuttle.rohan.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
    @Autowired
    PaymentService PaymentServiceObj;

    public static void main (String[] args) {

        SpringApplication.run(Module1IntroductionApplication.class, args);
        //System.out.println(3);
        //PaymentServiceObj.pay();
	}

    @Override
    public void run(String... args) throws Exception {

        System.out.println(PaymentServiceObj.hashCode());
        PaymentServiceObj.pay();
    }
}
