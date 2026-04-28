package org.acme.messaging;

import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.acme.events.OrderCreatedEvent;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderEventsConsumer {
    @Incoming("order-created")
    public void onOrderCreated(OrderCreatedEvent event) {
        System.out.println("Received order created event: " + event);
        // Here you can add logic to send notifications, e.g., via email or SMS to the customer.
    }
}