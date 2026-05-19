# Voxel AI Game

## Requirements
- Java 17+
- Maven
- Docker
- Docker Compose

## Run servers
```
docker compose up --build
```

## Pull Ollama model
```
docker exec -it voxel-ai-game-ollama-1 ollama pull llama3.1
```

## Run client
```
cd game-client
mvn clean compile exec:java -Dexec.mainClass="com.voxel.client.MainGame"
```

## Test API
```
curl http://localhost:8080/health
curl http://localhost:8081/health
```
# game
