package com.BinarySeint.vsRabbit.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Exchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.stereotype.Service;

@Service 
public class RabbitAdminService {

    private static final Logger log = LoggerFactory.getLogger(RabbitAdminService.class);
    private final AmqpAdmin amqpAdmin;

    // Inyección de dependencias por constructor
    public RabbitAdminService(AmqpAdmin amqpAdmin) {
        this.amqpAdmin = amqpAdmin;
    }

    public void createQueue(String queueName) {
        Queue queue = new Queue(queueName, true);
        amqpAdmin.declareQueue(queue);
        log.info("✅ Cola creada exitosamente en el broker: {}", queueName);
    }

    public void deleteQueue(String queueName) {
        amqpAdmin.deleteQueue(queueName);
        log.info("🗑️ Cola eliminada del broker: {}", queueName);
    }
    public void createExchange(String exchangeName, String type) {
        Exchange exchange = "topic".equalsIgnoreCase(type)
                ? new TopicExchange(exchangeName, true, false)
                : new DirectExchange(exchangeName, true, false);
        amqpAdmin.declareExchange(exchange);
        log.info("✅ Exchange '{}' (tipo: {}) creado exitosamente", exchangeName, type);
    }

    public void deleteExchange(String exchangeName) {
        amqpAdmin.deleteExchange(exchangeName);
        log.info("🗑️ Exchange '{}' eliminado del broker", exchangeName);
    }

    // --- BINDINGS ---
    public void createBinding(String queueName, String exchangeName, String routingKey) {
        Binding binding = new Binding(
                queueName,
                Binding.DestinationType.QUEUE,
                exchangeName,
                routingKey,
                null
        );
        amqpAdmin.declareBinding(binding);
        log.info("🔗 Binding creado: Exchange '{}' -> Cola '{}' [Key: {}]", exchangeName, queueName, routingKey);
    }
}