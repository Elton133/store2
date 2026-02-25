package com.eltonlearning.store2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("email")
@Primary
public class EmailNotificationService implements NotificationService{

    @Value("${server-settings.host}")
    private String host;

    @Value("${server-settings.port}")
    private String port;

    @Override
    public void send(String message, String recipientEmail) {
        System.out.println("Email");
        System.out.println("Sending message: "+ message);
        System.out.println("Recipient Email: "+ recipientEmail);
        System.out.println("Host: "+ host);
        System.out.println("Port: "+ port);
    }
}
