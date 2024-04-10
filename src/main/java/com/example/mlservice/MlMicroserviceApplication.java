package com.example.mlservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
@RestController
public class MlMicroserviceApplication {

    // In a real application, this would be a more sophisticated model loading/serving mechanism
    // For demonstration, we'll simulate a simple model that returns a fixed prediction
    private final Map<String, String> loadedModels = new ConcurrentHashMap<>();

    public MlMicroserviceApplication() {
        // Simulate loading a model on startup
        loadedModels.put("sentiment_model", "ready");
        loadedModels.put("fraud_model", "ready");
        System.out.println("ML Microservice initialized. Loaded models: " + loadedModels.keySet());
    }

    public static void main(String[] args) {
        SpringApplication.run(MlMicroserviceApplication.class, args);
    }

    /**
     * Health check endpoint for the microservice.
     * @return A string indicating the service status.
     */
    @GetMapping("/health")
    public String health() {
        return "ML Microservice is up and running!";
    }

    /**
     * Endpoint to get information about loaded models.
     * @return A map of loaded model names and their status.
     */
    @GetMapping("/models")
    public Map<String, String> getLoadedModels() {
        return Collections.unmodifiableMap(loadedModels);
    }

    /**
     * Simulates an inference endpoint for a given model.
     * @param modelName The name of the model to use for inference.
     * @param inputData The input data for the model (e.g., JSON payload).
     * @return A ResponseEntity containing the prediction or an error message.
     */
    @PostMapping("/predict/{modelName}")
    public ResponseEntity<Map<String, Object>> predict(@RequestParam String modelName, @RequestBody Map<String, Object> inputData) {
        if (!loadedModels.containsKey(modelName)) {
            return new ResponseEntity<>(Map.of("error", "Model not found: " + modelName), HttpStatus.NOT_FOUND);
        }

        // Simulate model inference based on input data
        // In a real scenario, this would involve calling the actual ML model
        System.out.println("Received prediction request for model: " + modelName + " with data: " + inputData);

        Map<String, Object> predictionResult = new ConcurrentHashMap<>();
        predictionResult.put("model", modelName);
        predictionResult.put("input", inputData);

        if ("sentiment_model".equals(modelName)) {
            String text = (String) inputData.getOrDefault("text", "");
            if (text.toLowerCase().contains("bad") || text.toLowerCase().contains("negative")) {
                predictionResult.put("prediction", "negative");
                predictionResult.put("confidence", 0.95);
            } else if (text.toLowerCase().contains("good") || text.toLowerCase().contains("positive")) {
                predictionResult.put("prediction", "positive");
                predictionResult.put("confidence", 0.90);
            } else {
                predictionResult.put("prediction", "neutral");
                predictionResult.put("confidence", 0.75);
            }
        } else if ("fraud_model".equals(modelName)) {
            Double amount = (Double) inputData.getOrDefault("amount", 0.0);
            if (amount > 1000.0 && Math.random() > 0.7) { // Simulate some fraud logic
                predictionResult.put("prediction", "fraudulent");
                predictionResult.put("score", 0.88);
            } else {
                predictionResult.put("prediction", "legitimate");
                predictionResult.put("score", 0.99);
            }
        } else {
            predictionResult.put("prediction", "unknown");
            predictionResult.put("message", "Simulated prediction for generic model");
        }

        return new ResponseEntity<>(predictionResult, HttpStatus.OK);
    }

    /**
     * Endpoint to dynamically load a new model (simulated).
     * @param modelName The name of the model to load.
     * @return A confirmation message.
     */
    @PostMapping("/loadModel")
    public ResponseEntity<String> loadModel(@RequestParam String modelName) {
        if (loadedModels.containsKey(modelName)) {
            return new ResponseEntity<>("Model " + modelName + " already loaded.", HttpStatus.OK);
        }
        loadedModels.put(modelName, "loading");
        // Simulate actual model loading logic here
        new Thread(() -> {
            try {
                Thread.sleep(2000); // Simulate loading time
                loadedModels.put(modelName, "ready");
                System.out.println("Model " + modelName + " loaded successfully.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                loadedModels.put(modelName, "failed");
                System.err.println("Model " + modelName + " loading interrupted.");
            }
        }).start();
        return new ResponseEntity<>("Attempting to load model: " + modelName, HttpStatus.ACCEPTED);
    }
}
