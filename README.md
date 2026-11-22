# ABC Bank Web

Brochureware site for the hypothetical ABC Bank. Static HTML served by Spring Boot 3.3.5, using Bootstrap 5.3.3 and jQuery 3.7.1 from CDN.

## Prerequisites
- Java 21
- Maven 3.9.14
- Docker 29.6.2

## Images
Place these files in `src/main/resources/static/images/`:
- `image1.jpeg` (Home banner)
- `image2.jpeg` (Savings)
- `image3.jpeg` (Mortgage)

## Run locally with Maven
    mvn clean package
    java -jar target/com.abc.web-1.0.0.jar

Open http://localhost:8080

## Run with Docker
    docker build -t abc-web:1.0.0 .
    docker run --rm -p 8080:8080 abc-web:1.0.0

Open http://localhost:8080

## Note
All rates are illustrative samples for demonstration only.
