# Skyblock Guide Mod

Fabric mod setup voor Minecraft 1.21.11 met Fabric API.

## Vereisten

- Java 21
- Gradle 8.14.3 of nieuwer

## Taken

```powershell
gradle runClient
gradle build
```

De gebouwde mod staat daarna in `build/libs`.

## Gradle Wrapper toevoegen

Als Gradle lokaal beschikbaar is, kun je een wrapper toevoegen met:

```powershell
gradle wrapper --gradle-version 8.14.3
```

Daarna kun je `./gradlew runClient` en `./gradlew build` gebruiken.
