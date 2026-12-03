package com.fieldops.labs.di;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class InterventionServiceTest {

    @Test
    void shouldSendClosingMessage() {
        FakeNotificationService fakeNotificationService = new FakeNotificationService();
        InterventionService interventionService = new InterventionService(fakeNotificationService);

        interventionService.completeIntervention(42L);

        assertEquals("Intervention #42 clôturée", fakeNotificationService.getMessageSaved());
    }
    
}
