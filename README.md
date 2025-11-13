Tawa Food Kit App Backend - Minimal Spring Boot backend 
------------------------------------------------
How to run (requires Java 17 and Maven):

1. unzip tawa-food-kit-app-back.zip
2. mvn clean package
3. mvn spring-boot:run
4. H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:tawadb)
5. Endpoints:
   - POST /api/auth/register
   - POST /api/auth/login
   - GET  /api/products
   - POST /api/products
   - GET  /api/cart/user/{userId}
   - POST /api/cart
   - POST /api/orders

Notes:
- This is a minimal starter. For production: secure endpoints, add JWT filter, exception handling, proper DTOs, validations.
