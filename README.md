# Scalable ML Microservice

## Project Overview

This project demonstrates a scalable machine learning microservice built using Java and Spring Boot. The service is designed to serve trained AI models, providing a robust and efficient way to integrate machine learning predictions into larger applications. It focuses on best practices for microservice architecture, including containerization, API design, and deployment considerations for high availability and performance.

## Features

*   **Model Serving:** Exposes trained machine learning models via RESTful APIs.
*   **Spring Boot:** Leverages Spring Boot for rapid development and easy deployment.
*   **Containerization:** Dockerfile included for containerizing the microservice.
*   **Scalability:** Designed to be horizontally scalable to handle high request loads.
*   **Health Checks & Monitoring:** Basic endpoints for service health and integration with monitoring tools.

## Technologies Used

*   **Java:** Primary programming language.
*   **Spring Boot:** Framework for building the microservice.
*   **Maven:** Build automation tool.
*   **Docker:** For containerization.
*   **ONNX Runtime/TensorFlow Serving (via REST):** (Planned) For integrating and serving various ML models.

## Getting Started

### Prerequisites

*   Java 11 or higher
*   Maven 3.6+
*   Docker (optional, for containerization)

### Installation

1.  Clone the repository:

    ```bash
git clone https://github.com/Thowed5/Scalable-ML-Microservice.git
cd Scalable-ML-Microservice
    ```

2.  Build the project using Maven:

    ```bash
mvn clean install
    ```

### Usage

To run the microservice:

```bash
java -jar target/ml-microservice-0.0.1-SNAPSHOT.jar
```

The service will be available at `http://localhost:8080`.

To build and run with Docker:

```bash
docker build -t ml-microservice .
docker run -p 8080:8080 ml-microservice
```

## Project Structure

```
. 
├── src/main/java/com/example/mlservice/ # Java source code
│   ├── controller/       # REST controllers
│   ├── service/          # Business logic and model inference
│   └── MlMicroserviceApplication.java # Main application class
├── src/main/resources/   # Application configuration
├── src/test/java/com/example/mlservice/ # Test code
├── pom.xml               # Maven project file
├── Dockerfile            # Docker build file
├── README.md             # Project README file
└── .gitignore            # Git ignore file
```

## Contributing

Feel free to contribute by opening issues or submitting pull requests.

## License

This project is licensed under the Apache 2.0 License - see the [LICENSE](LICENSE) file for details.
