# IPL Players' Database & Club Marketplace

![Java](https://img.shields.io/badge/Java-23-orange?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/UI-JavaFX-007396?logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Build-Maven%20Wrapper-C71A36?logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Client--Server%20Sockets-2ea44f)

A multi-client desktop application built with **JavaFX**, **Java TCP Sockets**, and **Maven** for managing an IPL cricket players' database, exploring club squads and salary statistics, and **buying/selling players in real time between clubs**.

---

## Table of Contents

- [Features](#features)
- [Screenshots](#screenshots)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [How to Run on Another PC](#how-to-run-on-another-pc)
  - [Step 1: Clone the Repository](#step-1-clone-the-repository)
  - [Option A: Run in IntelliJ IDEA (Easiest)](#option-a-run-in-intellij-idea-easiest)
  - [Option B: Run in VS Code](#option-b-run-in-vs-code)
  - [Option C: Manual Terminal Commands (macOS / Linux / Windows)](#option-c-manual-terminal-commands-macos--linux--windows)
- [Testing Buy & Sell Across Clubs](#testing-buy--sell-across-clubs)
- [Troubleshooting](#troubleshooting)
- [Tech Stack](#tech-stack)
- [Author](#author)

---

## Features

### Global Players' Database
Accessible directly from the **Login** screen via the **Database** button:
- **Search:** Look up player information across the entire database.
- **Add Players:** Add new players into the system.
- **Country-Wise Player:** View player counts grouped by country.

### Club Login & Squad Dashboard
Sign in with your **Club Name** and **Password** (or click **Reset** to clear fields):
- **Full Squad Roster:** View every player in your club with `Name`, `Country`, `Age`, `Club`, `Number`, `Height`, `Position`, and `Salary`.
- **Player Info:** Inspect detailed information for players.
- **Filters & Search:** Filter squad players by **Name**, **Position**, **Country**, or **Salary Range**.
- **Club Statistics:** Instantly compute **Total Yearly Salary**, **Max Height**, **Max Age**, and **Max Salary**.
- **Session Management:** Log out safely back to the login screen with **Logout**.

### Real-Time Club Transfer Market (Client-Server)
Powered by a multithreaded socket server (`server.Server` + `ReadThreadServer`) communicating with connected JavaFX clients (`ReadThread` + `SocketWrapper`):
- **Sell Players:** List a player from your club onto the shared **Player Market**.
- **Buy Players:** Browse listed players from other clubs in the **Player Market** and purchase them into your squad.
- **Multi-Client Support:** Launch multiple client instances at once to trade players live between different clubs.

---

## Screenshots

| Login Screen | Players' Database | Club Home & Marketplace |
| :---: | :---: | :---: |
| ![Login Screen](screenshots/login.png) | ![Players' Database](screenshots/database.png) | ![Club Home Dashboard](screenshots/home.png) |

---

## Project Structure

```text
.
├── src/main/java/
│   ├── BuySell/              # Buy/Sell/Get player request & response objects
│   ├── Controller/           # JavaFX controllers (Login, Menu, Home, Search, Addplayer, CountryPlayer)
│   ├── Helper/               # Login model & SocketWrapper TCP networking utility
│   ├── Samples/              # Models & logic (Player, Country, FileOperations, Search, FrequentMethods)
│   ├── server/               # Server, ReadThreadServer, ReadThread, and JavaFX Main entry point
│   └── module-info.java
├── src/main/resources/
│   └── com/example/demo/     # FXML views (login, menu, home, Search, addplayer, countryplayercount)
├── screenshots/              # README preview images
├── pom.xml                   # Maven config (targets JDK 23; javafx-maven-plugin -> server.Main)
├── mvnw / mvnw.cmd           # Maven Wrapper (no global Maven install required)
├── run-server.ps1            # Windows PowerShell launcher for the server
└── run-client.ps1            # Windows PowerShell launcher for the JavaFX client
```

---

## Prerequisites

- **JDK 23** (`pom.xml` compiles for Java 23, and bundled UI libraries require Java 21+)
- **Git** (to clone the repository)
- **No manual Maven installation needed** — the included `mvnw` / `mvnw.cmd` wrapper automatically downloads Maven.

---

## How to Run on Another PC

> **Important:** This is a client-server app. **Always start the Server first**, then launch one or more **Client** windows.

### Step 1: Clone the Repository

Open a terminal and clone the repo (copy the exact HTTPS URL from the green **Code** button on GitHub):

```bash
git clone <paste-repo-https-url-here>
cd <repo-folder-name>
```

---

### Option A: Run in IntelliJ IDEA (Easiest)

1. **Install / Open:** Open IntelliJ IDEA → **File → Open...** → select the cloned project folder (the one containing `pom.xml`).
2. **Load Maven Dependencies:** Wait for the bottom progress bar to finish importing Maven. If anything looks red, open the **Maven** panel on the right edge and click **Reload All Maven Projects**.
3. **Select JDK 23:** Go to **File → Project Structure → Project → SDK** and choose **JDK 23**.
   - *Don't have JDK 23 installed?* Click the SDK dropdown → **Download JDK** → choose **Version 23** and download it right inside IntelliJ.
4. **Start the Server (run first):** Open `src/main/java/server/Server.java` and click the green **Run (▶)** button next to `main`. Leave it running.
5. **Start the JavaFX Client:** Open the **Maven** panel on the right → expand **Plugins** → **javafx** → double-click **`javafx:run`**.
6. *(Optional — Run 2+ clients at once)* Open **Run → Edit Configurations...**, select the `javafx:run` configuration, enable **Allow multiple instances** (under **Modify options**), and trigger `javafx:run` again to log into a second club simultaneously.

---

### Option B: Run in VS Code

1. **Install prerequisites:**
   - Install **JDK 23** (for example, Eclipse Temurin 23 or OpenJDK 23).
   - In VS Code Extensions (`Ctrl + Shift + X`), install **Extension Pack for Java** (by Microsoft).
2. **Open the project root:** **File → Open Folder...** → select the cloned folder containing `pom.xml` (do **not** open a subfolder like `src/main/java/server`).
3. **Open two side-by-side terminals:**
   - Press `` Ctrl + ` `` to open the Terminal panel.
   - Click the **Split Terminal** icon (or press `Ctrl + Shift + 5`) so you have a left pane and a right pane, both inside the project root.
4. **Start the Server (left terminal):**
   - **Windows PowerShell (using launcher script):**
     ```powershell
     .\run-server.ps1
     ```
     *(If PowerShell blocks `.ps1` scripts, run `powershell -ExecutionPolicy Bypass -File .\run-server.ps1`.)*
   - Leave this terminal open and waiting for connections.
5. **Start the Client (right terminal):**
   - **Windows PowerShell (using launcher script):**
     ```powershell
     .\run-client.ps1
     ```
     *(Or `powershell -ExecutionPolicy Bypass -File .\run-client.ps1`.)*
   - Repeat in a third terminal to log into a second club at the same time.

> **Tip:** Do **not** use Code Runner's play button on `Server.java` or `Main.java` directly—it only compiles a single file and misses sibling packages (`Samples`, `Helper`) and JavaFX module flags.

---

### Option C: Manual Terminal Commands (macOS / Linux / Windows)

If your system's default `java` is not JDK 23, point `JAVA_HOME` and `PATH` to your JDK 23 folder first:

```powershell
# Windows PowerShell (replace with your actual JDK 23 path)
$env:JAVA_HOME = "C:\path\to\jdk-23"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

```bash
# macOS / Linux (replace with your actual JDK 23 path)
export JAVA_HOME="/path/to/jdk-23"
export PATH="$JAVA_HOME/bin:$PATH"
```

Then run from the project root folder:

| OS | Terminal 1 (Server) | Terminal 2 (Client) |
| :--- | :--- | :--- |
| **Windows (PowerShell)** | `.\mvnw.cmd clean compile` then `java -cp target\classes server.Server` | `.\mvnw.cmd javafx:run` |
| **macOS / Linux** | `./mvnw clean compile && java -cp target/classes server.Server` | `./mvnw javafx:run` |

*(On macOS/Linux, if you get a permission error on `./mvnw`, run `chmod +x mvnw` once.)*

---

## Testing Buy & Sell Across Clubs

1. Start **`server.Server`** and leave it running.
2. Launch **Client 1** and log in as **Club A** (for example, `Kolkata Knight Riders`).
3. Select a player and click **Sell** to list that player on the **Player Market**.
4. Launch **Client 2**, log in as **Club B**, click **Player Market**, and buy the listed player—Club A and Club B rosters update through the shared server.

---

## Troubleshooting

| Error / Issue | Cause | Fix |
| :--- | :--- | :--- |
| `Fatal error compiling: invalid target release: 23` | `JAVA_HOME` points to an older JDK (e.g., Java 17). | Install/select **JDK 23**, update `JAVA_HOME` & `Path` (or IntelliJ Project SDK), then run `clean compile`. |
| `package Samples does not exist` | Compiled/ran `Server.java` from inside `src/main/java/server/`. | Run from the project root folder using `.\mvnw.cmd compile` or IntelliJ's green Run button. |
| `Could not find or load main class ... HelloApplication` | Outdated `pom.xml` template entry. | Verify `<mainClass>` in `pom.xml` under `javafx-maven-plugin` is `com.example.demo/server.Main`. |
| `running scripts is disabled on this system` | Windows PowerShell Execution Policy blocks `.ps1`. | Run `powershell -ExecutionPolicy Bypass -File .\run-server.ps1` (and same for `run-client.ps1`). |
| Login fails to connect / freezes | Server is not running yet. | Start `server.Server` in Terminal 1 **before** launching the JavaFX client. |
| `mvnw` permission denied (Linux/macOS) | Script lacks execute bit. | Run `chmod +x mvnw` once inside the project root. |

---

## Tech Stack

- **Language:** Java (JDK 23)
- **GUI:** JavaFX & FXML (`javafx-maven-plugin` 0.0.8)
- **Networking:** Java TCP Sockets (`Socket`, `ServerSocket`, Object Streams via `SocketWrapper`)
- **Build Tool:** Apache Maven (Maven Wrapper 3.8.5)
- **UI Libraries:** TilesFX / ToolboxFX / Countries / Heatmap (21.x)

---

## Author

**Nayeem Abdullah**  
Computer Science & Engineering, Bangladesh University of Engineering and Technology (BUET)
