package com.npep.registrationservice.event;

import com.npep.registrationservice.model.Registration;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RegistrationPublisher {
    private final RabbitTemplate rabbitTemplate;
    @Value("${rabbitmq.exchange}")
    private String exchange;
    @Value("${rabbitmq.routingkey}")
    private String routingKey;
    public RegistrationPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    public void sendRegistration(Registration registration) {
        rabbitTemplate.convertAndSend(exchange, routingKey, registration);
        System.out.println(" Registration envoye à la queue avec id de registration" + registration.getId());
    }
}
