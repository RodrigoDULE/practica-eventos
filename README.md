# Práctica de Eventos (Event-Oriented Programming)

This project was created to practice and explore **event-oriented programming** concepts in Java. It serves as a hands-on sandbox for implementing event publishers, listeners, and decoupled component communication.

## Technologies Used

* **Java** (e.g., Java 17 / 21)
* **Maven** (Dependency management & build tool via Maven Wrapper)
* **Spring Boot** *(update or remove if using plain Java / another framework)*

## Concepts Practiced

* Creating and publishing custom application events
* Handling events with dedicated listeners
* Decoupling business logic using event-driven patterns
* Synchronous vs. asynchronous event execution

## Getting Started

### Prerequisites
* Java JDK 17 or higher installed on your machine
* Git

### Installation & Execution

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/RodrigoDULE/practica-eventos.git](https://github.com/RodrigoDULE/practica-eventos.git)
   cd practica-eventos

2. **Build the porject using the Maven wrapper
   ```bash
   ./mvnw clean install

3. **Run teh Application:**
   ```bash
   ./mvnw spring-boot:run

## Project Structure

```text
src/
├── main/
│   ├── java/com/example/practica/
│   │   ├── eventos/           # Capa de datos (Repositorios)
│   │   ├── presentacion/         # Capa de negocio (Servicios y Modelos)
│   │   ├── servicio/    # Capa de presentación (JavaFX)
│   │   └── PracticaApplication.java
│   └── resources/
│       └── application.porperties  # Configuración de la aplicación
|       └── pantalla-botones.fxml # Vista de la pantalla de javaFX 
└── test/
    ├── java/                # Pruebas unitarias e integración
    └── resources/
        └── application-test.properties
```
