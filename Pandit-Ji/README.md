Pandit-Ji (Refactored Auth Base) - minimal, runnable
Run locally:
1. Create MySQL DB: CREATE DATABASE panditdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
2. Set env vars: MYSQL_HOST, MYSQL_PORT, MYSQL_DATABASE, MYSQL_USER, MYSQL_PASSWORD, APP_JWT_SECRET
3. mvn clean package
4. mvn spring-boot:run
