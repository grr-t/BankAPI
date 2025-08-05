
Приложение для управления банковскими счетами с REST API, реализованное на Java Spring Boot с использованием PostgreSQL.

## Возможности

-  **Управление балансом**: Просмотр, пополнение и снятие средств
-  **История операций**: Просмотр всех транзакций с фильтрацией по дате
-  **Безопасность операций**: Транзакционная обработка изменений баланса
-  **Гибкая конфигурация**: Настройки подключения к БД через properties-файл
    

## Cтек

- **Язык**: Java 17
- **Фреймворк**: Spring Boot 3.2+
- **База данных**: PostgreSQL
- **Сборка**: Maven
- **API**: RESTful
    

## Запуск приложения

### Требования
- Java 17+
- PostgreSQL 12+
- Maven 3.8+
    

### Установка и запуск

1. Клонируйте репозиторий:
git clone https://github.com/your-username/bank-account-api.git
cd bank-account-api

2. Создайте базу данных PostgreSQL:
CREATE DATABASE bank_db;

3. Настройте подключение к БД (файл `src/main/resources/application.properties`):
    

properties

spring.datasource.url=jdbc:postgresql://localhost:5432/bank_db
spring.datasource.username=your-username
spring.datasource.password=your-password

4. Соберите и запустите приложение:
mvn clean package
java -jar target/bank-account-api-1.0.0.jar

## REST API Endpoints

### Получение баланса
GET /api/account/balance?userId={id}

### Пополнение счета
POST /api/account/put?userId={id}&amount={sum}

### Снятие денег
POST /api/account/take?userId={id}&amount={sum}

### История операций
GET /api/account/operations?userId={id}&startDate={date}&endDate={date}

## Примеры запросов

### Получение баланса

curl -X GET "http://localhost:8080/api/account/balance?userId=1"

### Пополнение счета

curl -X POST "http://localhost:8080/api/account/put?userId=1&amount=100"

### Снятие денег

curl -X POST "http://localhost:8080/api/account/take?userId=1&amount=50"

### История операций

curl -X GET "http://localhost:8080/api/account/operations?userId=1&startDate=2024-01-01T00:00:00&endDate=2024-01-31T23:59:59"

