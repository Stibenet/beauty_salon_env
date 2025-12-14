# Используем официальный образ Eclipse Temurin (OpenJDK) версии 21
FROM eclipse-temurin:21-jdk-alpine

# Устанавливаем рабочую директорию в контейнере
WORKDIR /app

# Копируем JAR файл из target
COPY backend/target/backend-0.0.1-SNAPSHOT.jar app.jar

# Открываем порт, который будет использовать приложение
EXPOSE 8080

# Команда запуска приложения
ENTRYPOINT ["java", "-jar", "app.jar"]