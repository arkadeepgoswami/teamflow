package com.teamflow.teamflow_api.controller;

import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private final MongoTemplate mongoTemplate;

    public HealthController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {

        try {
            // Actually communicate with MongoDB
            mongoTemplate.executeCommand(
                new Document("ping", 1)
            );

            return ResponseEntity.ok(
                Map.of(
                    "status", "UP",
                    "application", "TeamFlow API",
                    "database", "CONNECTED"
                )
            );

        } catch (Exception exception) {

            return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(
                    Map.of(
                        "status", "DOWN",
                        "application", "TeamFlow API",
                        "database", "DISCONNECTED"
                    )
                );
        }
    }
}




/* import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map health(){
        return Map.of(
                "status","up",
                "application","TeamFlow API"
        );
    }

}
 */