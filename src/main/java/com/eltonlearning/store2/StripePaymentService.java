package com.eltonlearning.store2;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service
//@Qualifier("stripe")
public class StripePaymentService implements PaymentService {
    @Value("${stripe.apiUrl}")
    private String apiUrl;

    @Value("${stripe.enabled}")
    private boolean enabled;

//    we can give it a default value of 3000
    @Value("${stripe.timeout:3000}")
    private int timeout;

    @Value("{stripe.supported-currencies}")
    private List<String> supportedCurrencies;

    @Override
    public void processPayment(double amount){
        System.out.println("STRIPE");
        System.out.println("API URL:" + apiUrl);
        System.out.println("Enabled: "+ enabled);

        System.out.println("Amount: " + amount);
    }
}
