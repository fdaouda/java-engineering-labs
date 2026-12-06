package com.fieldops.labs.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringContextExperiment {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext annotationConfigApplicationContext = new AnnotationConfigApplicationContext();

        annotationConfigApplicationContext.scan("com.fieldops.labs.di");
        annotationConfigApplicationContext.refresh();
        NotificationService notificationService = annotationConfigApplicationContext.getBean(NotificationService.class);
        notificationService.send("Premier bean Spring");
        annotationConfigApplicationContext.close();
    }
    
}
