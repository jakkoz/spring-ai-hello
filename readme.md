# Spring AI Agent Demo

A simple **Spring Boot 3.5 / Java 23** application showing how to use  
[Spring AI](https://spring.io/projects/spring-ai) with the **OpenAI API**.

The app exposes a single endpoint:

```
GET /ask?q=<your question>
```

It sends the question to an OpenAI model (configured in `application.yml`)  
and returns the model’s answer. Example tools are included for date/time  
and mock weather queries.

---

## Requirements
* Java 23+
* Gradle 8+
* [OpenAI API key](https://platform.openai.com/account/api-keys)

---

## Setup
1. Export your OpenAI key:
   ```bash
   export OPENAI_API_KEY="sk-xxxxxxxx"
   ```
2. (Optional) Change the model in `src/main/resources/application.yml`:
   ```yaml
   spring:
     ai:
       openai:
         chat:
           options:
             model: gpt-4o-mini
   ```

---

## Run
Build and start:
```bash
./gradlew bootRun
```
The server starts on **http://localhost:8080**.

---

## Example Request
Ask the agent a question:
```bash
curl "http://localhost:8080/ask?q=What%20time%20is%20it%20in%20Warsaw?"
```

Sample response:
```
It is 14:45 in Warsaw and the weather is sunny.
```

---

## Project Structure
* `AgentDemoApplication.java` – Spring Boot entry point
* `AgentController.java` – REST controller with `/ask` endpoint
* `DateTimeTools.java`, `WeatherService.java` – example tools

---
