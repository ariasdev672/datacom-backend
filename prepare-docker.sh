#!/bin/sh
set -e
cd "$(dirname "$0")"

echo "Compilando JAR..."
chmod +x gradlew
./gradlew clean bootJar -x test --no-daemon

mkdir -p docker
JAR="$(ls -1 build/libs/*.jar | grep -v plain | head -1)"
cp "$JAR" docker/app.jar

echo "Listo: docker/app.jar ($(du -h docker/app.jar | cut -f1))"
echo "Config Docker tenants: allTenants-docker/"
