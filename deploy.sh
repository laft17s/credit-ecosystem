#!/bin/bash

# Credit Ecosystem Deployment Script
# This script automates the build and startup process from within the project folder

echo "🚀 Starting Deployment Process from credit-ecosystem..."

# 1. Package all modules (Microservices and Repositories)
echo "📦 Step 1: Compiling all modules with Maven..."

# Asegurar el uso de Java 21 para la compilación
if [ -x "/usr/libexec/java_home" ]; then
    export JAVA_HOME=$(/usr/libexec/java_home -v 21 2>/dev/null)
    if [ -z "$JAVA_HOME" ]; then
        echo "❌ Error: Java 21 no está instalado o no se encuentra en el sistema."
        exit 1
    fi
    export PATH=$JAVA_HOME/bin:$PATH
    echo "☕ Using Java 21 at $JAVA_HOME"
    java -version
    mvn -version
fi

# Using mvn since we are in the parent directory. 
# If you have mvnw in this folder, you can change it to ./mvnw
mvn clean package -DskipTests

if [ $? -ne 0 ]; then
    echo "❌ Maven build failed. Please check the logs."
    exit 1
fi

# 2. Clean up previous Docker environment
echo "🧹 Step 2: Cleaning up existing Docker containers and volumes..."
docker compose down -v

# 3. Build and start the environment
echo "🐳 Step 3: Building and starting Docker containers..."
docker compose up --build -d

echo "✅ Deployment successful!"
echo "🌐 Frontend available at: http://localhost:4200"
echo "⚙️  Orchestrator API at: http://localhost:8080"
echo "📜 To see logs, run: docker compose logs -f"
