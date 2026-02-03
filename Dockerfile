FROM maven:3.9.6-eclipse-temurin-17

WORKDIR /app

# Copy only the inner project
COPY proposal/ .

RUN mvn clean package -DskipTests

EXPOSE 8080

CMD ["sh", "-c", "java -jar target/*.jar"]
