"# OnlineFoodOrderApp"





A Spring Boot based Online Food Ordering Application with \*\*Swagger API Documentation\*\*.



\## Features

\- Manage restaurants, foods,users and orders.

\- Browse food items, place and track orders.

\- Swagger UI for API documentation.



\## How to Run



```bash

\# clone

git clone https://github.com/<your-username>/OnlineFoodOrderApp.git

cd OnlineFoodOrderApp

\# run (Maven)

mvn spring-boot:run

\# or build and run

mvn clean package \&\& java -jar target/\*.jar

```





\## Swagger

After the app starts, open the Swagger UI:



```

http://localhost:8089/swagger-ui/index.html

```

> If your server runs on a different port, replace `8089` accordingly. The OpenAPI JSON is available at `/v3/api-docs`.





\## Tech Stack

\- Spring Boot

\- Spring Web, Spring Data JPA, Hibernate

\- MySQL

\- Swagger / springdoc-openapi (OpenAPI 3)

\- Maven





\## Configuration

Add your database config in `src/main/resources/application.properties`:



```properties

spring.datasource.url=jdbc:mysql://localhost:3306/online\_food\_order

spring.datasource.username=<user>

spring.datasource.password=<password>

spring.jpa.hibernate.ddl-auto=update

server.port=8089

```











