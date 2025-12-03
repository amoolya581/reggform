# Use official Temurin OpenJDK image (works)
FROM eclipse-temurin:17

# Set working directory
WORKDIR /app

# Copy Java source file
COPY App.java /app

# Compile Java program
RUN javac App.java

# Run Java program
ENTRYPOINT ["java", "App"]
