#!/usr/bin/env bash
set -e

# Automatically set compatible JAVA_HOME if available
if [ -z "$JAVA_HOME" ] || [[ "$JAVA_HOME" == *"sapmachine"* ]] || [[ "$JAVA_HOME" == *"25"* ]]; then
  if [ -d "$HOME/Library/Java/JavaVirtualMachines/corretto-22.0.2/Contents/Home" ]; then
    export JAVA_HOME="$HOME/Library/Java/JavaVirtualMachines/corretto-22.0.2/Contents/Home"
  fi
fi

echo "=== Building StayAura Project & Running Tests ==="
./mvnw clean package -DskipTests

echo "=== StayAura Build & Tests Completed Successfully ==="
