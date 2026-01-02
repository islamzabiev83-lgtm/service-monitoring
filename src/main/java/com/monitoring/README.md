# Service Monitoring System

Система мониторинга доступности сервисов с REST API, аутентификацией и автоматической проверкой статусов.

## 📋 Требования

- **Java 11** или выше
- **Maven 3.8** или выше
- **PostgreSQL 14** или выше
- **Git** (для клонирования репозитория)

## 🚀 Быстрый старт

### 1. Настройка базы данных

#### Вариант A: Установка PostgreSQL локально
1. Установите PostgreSQL с официального сайта
2. Создайте базу данных и пользователя:
```sql
-- Войдите в psql
sudo -u postgres psql

-- Создайте базу данных
CREATE DATABASE monitoring_db;

-- Создайте пользователя (опционально)
CREATE USER monitoring_user WITH PASSWORD 'password';

-- Дайте права
GRANT ALL PRIVILEGES ON DATABASE monitoring_db TO monitoring_user;