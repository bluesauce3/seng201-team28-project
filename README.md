# Underwater Wonders

## Requirements

- **Java 23 or later**

## Running the Game

### From the distribution

1. Extract the zip/tar archive.
2. Open the extracted folder.
3. Run the launcher script inside the `bin/` folder:
   double-click `bin\SENG201_Project.bat`, or run it from a terminal:
    ```
    bin\SENG201_Project.bat
    ```

The game will open in fullscreen automatically.

---

## Building and Running from Source

### Prerequisites

- **JDK 23 or later**
- **Git**

---

### 1. Clone the Repository

Open a terminal and run:

```
git clone <repository-url>
cd SENG201-Project
```

---

### 2. Open in IntelliJ IDEA

1. Open **IntelliJ IDEA**.
2. Go to **File → Open**.
3. Navigate to the cloned `SENG201-Project` folder and click **OK**.
4. IntelliJ will detect the `build.gradle` file and prompt you to **Load Gradle Project** — click it.
5. Wait for Gradle to sync and download dependencies (progress bar at the bottom).
6. Make sure IntelliJ is using **JDK 23**:
   - Go to **File → Project Structure → Project**.
   - Set **SDK** to JDK 23
7. To run the game from IntelliJ, open `Launcher.java` (`src/main/java/.../Launcher.java`) and click the green **Run** arrow next to `main()`, or use the pre-configured **Gradle run** task in the Gradle tool window: **Tasks → application → run**.

---

### 3. Run from the Terminal

All commands are run from inside the `SENG201-Project` folder.

**Run the game:**
```
# Windows (PowerShell or Command Prompt)
.\gradlew run

# macOS / Linux
./gradlew run
```

**Run the tests:**
```
.\gradlew test        # Windows
./gradlew test        # macOS / Linux
```

**Build a distributable zip:**
```
.\gradlew distZip     # Windows
./gradlew distZip     # macOS / Linux
```

The zip is output to `build/distributions/SENG201_Project-1.0-SNAPSHOT.zip`. Extract it and run `bin\SENG201_Project.bat` (Windows) or `bin/SENG201_Project` (macOS/Linux) to launch the game.
