# healthcareManagmentSystem

Simple Healthcare Management System
- Java 17, Spring Boot 3.2.5, MySQL (hmsdb)
- ModelMapper for DTO <-> Entity mapping
- No security, logic inside service layer
- Each service has mapToEntity() and mapToDto() helpers

How to run:
1. Create database `hmsdb` in MySQL.
2. Update `src/main/resources/application.properties` if needed.
3. Run: mvn clean install && mvn spring-boot:run
