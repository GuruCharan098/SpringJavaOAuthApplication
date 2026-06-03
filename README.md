# Spring Boot OAuth2 Student Management System 
## Project Overview 
This is spring boot application that uses google OAuth2 authentication for secure login and allows users to manage student records. 

## Features 

- Google OAuth2 Login 
- Spring Security
- Student CRUD Operation 
- Thymeleaf Frontend
- MySQL Database Integration 
- Secure Authentication and Authorization 

##  Technologies Used

- Java
- Spring Boot
- Spring Security OAuth2
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven

## prerequisites

- Java 21
- Maven
- MySQL
- Google OAuth2 Client ID and Client Secret

## Configuration 
Create an `application.properties` file in :
src/main/resources/

Example : 

spring.application.name=SpringOAuthApplication

spring.datasource.url=jdbc:mysql://localhost:3306/Studentdatabase
spring.datasource.username=root
spring.datasource.password=root123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.thymeleaf.cache=false

spring.security.oauth2.client.registration.google.client-id= Your_Client_Id
spring.security.oauth2.client.registration.google.client-secret=Your_Client_SecretKey
spring.security.oauth2.client.registration.google.scope=email,profile

spring.security.oauth2.client.registration.google.redirect-uri=http://localhost:8081/login/oauth2/code/google

server.port=8081


## Run Project 

```bash
mvn spring boot:run
```

## Login 
1. Open 
```http://loaclhost/8081```
2. Click login with Google
3. Authenticate using your google account

## Project Structure 
``` text
src
 |
 |- main
     |
     |- java
     |   |- ConfigurationPack
     |   |- ControllerPack 
     |   |- Service
     |   |- RepositoryPack
     |    |- EnityPack 
     |
     |-- resources
              |- templates
              |- static 
              |- application.properties
              |- application-example.properties
```

## Author 
 Guru charan das
 
## License
 This project is for learning and educational purpose. 







