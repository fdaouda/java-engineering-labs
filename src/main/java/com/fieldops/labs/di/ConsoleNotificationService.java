package com.fieldops.labs.di;

public class ConsoleNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println(message);
    }
}
