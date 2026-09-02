#!/usr/bin/env bash
set -e

echo "=== Starting StayAura Local Development ==="

# Automatically set compatible JAVA_HOME if available
if [ -z "$JAVA_HOME" ] || [[ "$JAVA_HOME" == *"sapmachine"* ]] || [[ "$JAVA_HOME" == *"25"* ]]; then
  if [ -d "$HOME/Library/Java/JavaVirtualMachines/corretto-22.0.2/Contents/Home" ]; then
    export JAVA_HOME="$HOME/Library/Java/JavaVirtualMachines/corretto-22.0.2/Contents/Home"
  fi
fi

if [ ! -f .env ]; then
  echo "[INFO] .env file not found. Creating from .env.example..."
  cp .env.example .env
fi

echo "[INFO] Launching Spring Boot Backend..."
./mvnw spring-boot:run
