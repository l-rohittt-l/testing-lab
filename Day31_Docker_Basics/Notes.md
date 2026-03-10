# Docker Basics for SDETs

## What is Docker?
Docker is a containerisation platform that packages applications and their dependencies into portable containers.

## Why Docker for SDETs?
- Run tests in isolated, consistent environments
- No "works on my machine" issues
- Run Selenium Grid with multiple browser nodes easily
- Spin up and tear down test environments quickly

## Key Concepts
| Term | Meaning |
|---|---|
| Image | Blueprint for a container (read-only) |
| Container | Running instance of an image |
| Dockerfile | Instructions to build an image |
| Docker Hub | Registry of public images |
| docker-compose | Define multi-container setups in YAML |

## Essential Docker Commands
```bash
# Pull an image
docker pull selenium/standalone-chrome

# Run a container
docker run -d -p 4444:4444 selenium/standalone-chrome

# List running containers
docker ps

# Stop a container
docker stop <container_id>

# Remove a container
docker rm <container_id>

# Build image from Dockerfile
docker build -t my-tests .

# View logs
docker logs <container_id>
```

## Selenium Grid in Docker
```yaml
# docker-compose.yml
version: "3"
services:
  selenium-hub:
    image: selenium/hub:4.0.0
    ports:
      - "4444:4444"

  chrome:
    image: selenium/node-chrome:4.0.0
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub

  firefox:
    image: selenium/node-firefox:4.0.0
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
```
Run: `docker-compose up -d`

## Sample Dockerfile for Selenium Java Framework
```dockerfile
FROM maven:3.8.6-openjdk-11
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
CMD ["mvn", "test", "-Dsurefire.suiteXmlFiles=testng.xml"]
```
