package com.example.mlservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MlMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MlMicroserviceApplication.class, args);
    }

    @GetMapping("/predict")
    public String predict(@RequestParam(value = "data", defaultValue = "default_data") String data) {
        // In a real application, this would involve loading a model and making a prediction
        return String.format("Prediction for ", data, ": This is a dummy prediction.");
    }

    @GetMapping("/health")
    public String health() {
        return "ML Microservice is up and running!";
    }
}
