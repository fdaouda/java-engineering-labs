package com.fieldops.labs.di;

public class InterventionService {
    private final NotificationService notificationService;

    public InterventionService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void completeIntervention(Long interventionId) {
        notificationService.send("Intervention #"+ interventionId + " clôturée");
    }
    
}
