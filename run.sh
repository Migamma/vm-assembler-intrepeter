#!/usr/bin/env bash
set -e

JAR="target/vm-assembler-interpreter-1.0-SNAPSHOT.jar"

if [ ! -f "$JAR" ]; then
    mvn clean package
fi

java -jar "$JAR" "$@"