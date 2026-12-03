package com.BinarySeint.vsRabbit.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.BinarySeint.vsRabbit.dto.QueueRequestDTO;
import com.BinarySeint.vsRabbit.service.RabbitAdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rabbitmq")
public class RabbitAdminController {

    private final RabbitAdminService adminService;

    public RabbitAdminController(RabbitAdminService adminService) {
        this.adminService = adminService;
    }

    // --- ENDPOINTS DE COLAS ---
    @PostMapping("/queues")
    public ResponseEntity<String> createQueue(@Valid @RequestBody QueueRequestDTO request) {
        adminService.createQueue(request.getQueueName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Cola declarada exitosamente: " + request.getQueueName());
    }

    @DeleteMapping("/queues/{name}")
    public ResponseEntity<String> deleteQueue(@PathVariable("name") String name) {
        adminService.deleteQueue(name);
        return ResponseEntity.ok("Cola eliminada exitosamente: " + name);
    }

    // --- ENDPOINTS DE EXCHANGES ---
    @PostMapping("/exchanges")
    public ResponseEntity<String> createExchange(@RequestBody Map<String, String> request) {
        String name = request.get("exchangeName");
        String type = request.getOrDefault("type", "direct");
        adminService.createExchange(name, type);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Exchange declarado exitosamente: " + name + " (" + type + ")");
    }

    @DeleteMapping("/exchanges/{name}")
    public ResponseEntity<String> deleteExchange(@PathVariable("name") String name) {
        adminService.deleteExchange(name);
        return ResponseEntity.ok("Exchange eliminado exitosamente: " + name);
    }

    // --- ENDPOINT DE BINDINGS ---
    @PostMapping("/bindings")
    public ResponseEntity<String> createBinding(@RequestBody Map<String, String> request) {
        String queueName = request.get("queueName");
        String exchangeName = request.get("exchangeName");
        String routingKey = request.get("routingKey");
        adminService.createBinding(queueName, exchangeName, routingKey);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Binding creado entre " + exchangeName + " y " + queueName);
    }
}