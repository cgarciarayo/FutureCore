FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src
COPY python ./python

RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk
WORKDIR /app

RUN apt-get update && apt-get install -y python3 python3-pip && rm -rf /var/lib/apt/lists/*
RUN ln -s /usr/bin/python3 /usr/bin/python

COPY --from=build /app/target/*.jar app.jar
COPY --from=build /app/python ./backend/python

RUN pip3 install --break-system-packages --no-cache-dir -r /app/backend/python/requirements.txt

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]