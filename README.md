# OAP2000 – Java Desktop CRUD-applikasjon

OAP2000 er en Java 8 desktop-applikasjon utviklet i 2023 som del av studier. Applikasjonen er publisert på GitHub i 2025 som en del av min portfolio. Prosjektet demonstrerer en klassisk CRUD-løsning med Swing-GUI og JDBC mot MySQL/SQLite.

## Teknologi
- Java 8 (JDK 1.8)
- Swing for GUI
- JDBC for database-tilkobling
- Database: MySQL (standard) eller SQLite (alternativ for lokal testing)
- Logging: SLF4J + Logback
- Bygg: Maven
- Test: JUnit 5

## Funksjonalitet
Applikasjonen er strukturert etter MVC-prinsipper (Controller, Model, View, DAO, Utils) og dekker:  
- CRUD på **Products**  
- CRUD på **Customers**  
- CRUD på **Employees**  
- CRUD på **Orders**  
- Rapportering: **Financial report**, **Payment report**, **Sales report**, **Stock report**  
- SQL Controller for databaseoperasjoner  
- User Controller for brukerstyring og innlogging (med passordhashing via jBCrypt)

## Kjøring

### 1. Klargjør database
**MySQL eksempel:**
```sql
CREATE DATABASE oap2000 CHARACTER SET utf8mb4;
CREATE USER 'oapuser'@'localhost' IDENTIFIED BY 'oapsecret';
GRANT ALL PRIVILEGES ON oap2000.* TO 'oapuser'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Konfigurasjon
Applikasjonen leser databaseinnstillinger fra en `config.json` i `src/main/resources/`.  
Av sikkerhetshensyn er denne filen lagt til i `.gitignore`.  

I stedet følger repoet med en `config.example.json` som viser forventet struktur:  
```json
[
  {
    "db_url": "jdbc:mysql://localhost:3306/oap2000",
    "db_user": "oapuser",
    "db_password": "oapsecret"
  }
]
```
Kopier denne til `config.json` og tilpass til ditt eget miljø før kjøring.

### 3. Bygg og kjør
```bash
mvn clean package
java -cp "target/OAP2000-0.0.1-SNAPSHOT.jar:target/dependency/*" no.johnny.pizzadise.App
```

Hvis du kjører fra en IDE (IntelliJ/Eclipse/NetBeans), start `App.java` direkte.

## Prosjektstruktur (forenklet)
```
src/main/java/no/johnny/pizzadise/
  App.java
  controller/
  dao/
  model/
  view/
  util/
src/main/resources/
  config.example.json
pom.xml
```

## Kjente begrensninger
- Utviklet med Java 8. Krever JDK 1.8 for problemfri kjøring.
- Konfigurasjonsfil (`config.json`) må opprettes manuelt lokalt.
- Enkel feilhåndtering, laget som læringsprosjekt.

## Lisens
Kode publisert for læring og referanse. Se LICENSE.
