package com.fieldops.labs.di;

public class DependencyInjectionExperiment {

    public static void main(String[] args){
        NotificationService notificationService = new ConsoleNotificationService();
        InterventionService interventionService = new InterventionService(notificationService);
        interventionService.completeIntervention(42L);
    }
    
}
