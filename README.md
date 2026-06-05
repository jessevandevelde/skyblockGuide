# Skyblock Guide Mod

Fabric mod setup for Minecraft 1.21.11 with Fabric API.

## Requirements

- Java 21
- Gradle 9.2.0 or newer

## Tasks

```powershell
gradle runClient
gradle build
```

The built mod jar will be generated in `build/libs`.

## Add the Gradle Wrapper

If Gradle is available locally, you can add a wrapper with:

```powershell
gradle wrapper --gradle-version 9.2.0
```

After that, use `./gradlew runClient` and `./gradlew build`.
