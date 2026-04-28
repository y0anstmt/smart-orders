package org.acme.events;

import java.time.Instant;

public record OrderCreatedEvent(
      Long orderId,
      Long userId,
      Double totalAmount,
      Instant timestamp
) {
}