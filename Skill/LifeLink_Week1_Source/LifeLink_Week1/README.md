# LifeLink Week 1 – Java domain model

## Requirements
- JDK 17 or later (sealed interfaces require Java 17+).
- Package: `com.lifelink.model`.

## Compile and run (from the project root)
Windows PowerShell:
```powershell
javac -d out src/main/java/com/lifelink/model/*.java
java -cp out com.lifelink.model.Week1Demo
```

The demo uses fixed dates and sample data. Passwords are placeholders; a real Spring Boot application must hash passwords and must not store plaintext passwords.

## Scope
This is a Week 1 domain-model starter based on the LifeLink abstract and presentation. It models users, donors, blood components, inventory, blood requests, request states and allocation strategies. It is not yet connected to Spring Boot controllers, MySQL, React, authentication, or real notification services.

The 90-day donor gap and component shelf lives (whole blood 35 days, platelets 5 days, plasma 365 days) follow the supplied presentation. Confirm medical/business rules with your guide before production use.
