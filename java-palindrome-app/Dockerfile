# Use official OpenJDK image
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy Java source file
COPY App.java /app

# Compile Java program
RUN javac App.java

# Run Java program
CMD ["java", "App"]
