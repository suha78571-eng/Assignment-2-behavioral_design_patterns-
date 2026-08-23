package org.example.behavioral.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SmsNotification implements Observer {
    @Override
    public void update(String message) {
        log.info("[SMS] {}", message);
    }
}
