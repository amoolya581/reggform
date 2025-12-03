# Use Alpine-based Java image (Temurin)
FROM eclipse-temurin:17-jdk-alpine

# Set working directory
WORKDIR /app

# Copy Java source
COPY App.java .

# Compile Java file
RUN javac App.java

# Run the calculator
CMD ["java", "App"]
