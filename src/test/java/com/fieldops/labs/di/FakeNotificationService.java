package com.fieldops.labs.di;


public class FakeNotificationService implements NotificationService {
    private String messageSaved;
    
    @Override 
    public void send(String message) {
        messageSaved = message;
    }

    public String getMessageSaved() {
        return messageSaved;
    }
    
}
