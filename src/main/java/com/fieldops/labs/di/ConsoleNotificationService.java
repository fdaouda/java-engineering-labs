package com.fieldops.labs.di;

import org.springframework.stereotype.Service;

@Service
public class ConsoleNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println(message);
    }
}
