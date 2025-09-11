FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy agent
COPY build/agent/opentelemetry-javaagent.jar /app/agent/

# Copy application
COPY build/libs/app.jar /app/

# Health check
HEALTHCHECK --interval=30s --timeout=3s \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

EXPOSE 8080

ENTRYPOINT ["java", "-javaagent:/app/agent/opentelemetry-javaagent.jar", "-jar", "app.jar"]

