# JavaFX Player Management & Marketplace

A client-server desktop application built with **JavaFX**, **Java sockets**, and **Maven** for browsing club players, viewing country-wise player counts, and buying/selling players across connected clients.

## Project Structure

```text
.
├── src/main/java/
│   ├── BuySell/         # Buy/sell/get player request & response objects
│   ├── Controller/      # JavaFX controllers (Login, Menu, Home, Search, Addplayer, CountryPlayer)
│   ├── Helper/          # Login model & SocketWrapper networking helper
│   ├── Samples/         # Core models & utilities (Player, Country, FileOperations, Search)
│   ├── server/          # Socket Server, client/server reader threads, and JavaFX Main entry point
│   └── module-info.java
├── src/main/resources/  # FXML layouts and UI assets
├── pom.xml              # Maven config (targets JDK 23, javafx-maven-plugin -> server.Main)
├── mvnw / mvnw.cmd      # Maven Wrapper (no global Maven install required)
├── run-server.ps1       # PowerShell launcher for the server (auto-selects JDK 23 if in ~/.jdks)
└── run-client.ps1       # PowerShell launcher for the JavaFX client
```

## Prerequisites

- **JDK 23** (note: `pom.xml` targets Java 23, and UI dependencies require Java 21+)
- No global Maven installation needed—use the bundled `mvnw.cmd` (Windows) or `./mvnw` (Linux/macOS).

## Quick Start (Windows PowerShell)

Always start the **server first**, then launch one or more **clients** in separate terminals from the project root:

**Terminal 1 — Server:**
```powershell
.\run-server.ps1
```

**Terminal 2 — Client:**
```powershell
.\run-client.ps1
```

*(To test buying/selling between two clubs at the same time, run `.\run-client.ps1` in a third terminal.)*

If PowerShell blocks `.ps1` scripts due to Execution Policy, run:
```powershell
powershell -ExecutionPolicy Bypass -File .\run-server.ps1
powershell -ExecutionPolicy Bypass -File .\run-client.ps1
```

## Manual Commands

If your default `JAVA_HOME` is not JDK 23, point the current session to it first:

```powershell
# Windows PowerShell (replace with your JDK 23 path)
$env:JAVA_HOME = "C:\path\to\jdk-23"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

Then run from the project root:

| OS | Terminal 1 (Server) | Terminal 2 (Client) |
| :--- | :--- | :--- |
| **Windows (PowerShell)** | `.\mvnw.cmd clean compile` then `java -cp target\classes server.Server` | `.\mvnw.cmd javafx:run` |
| **Linux / macOS** | `./mvnw clean compile && java -cp target/classes server.Server` | `./mvnw javafx:run` |

## Common Troubleshooting

- **`Fatal error compiling: invalid target release: 23`:** `JAVA_HOME` is pointing to an older JDK (e.g., Java 17). Set `JAVA_HOME` to JDK 23 and run `.\mvnw.cmd clean compile`.
- **`package Samples does not exist` when running `Server.java`:** Do not run `Server.java` from inside `src/main/java/server/`. Always compile and run from the project root folder.
- **`Could not find or load main class ... HelloApplication`:** Check `pom.xml` under `javafx-maven-plugin` and ensure `<mainClass>` is set to `com.example.demo/server.Main`.
- **Connection failed on login:** Confirm Terminal 1 (`server.Server`) is running before launching `run-client.ps1`.
