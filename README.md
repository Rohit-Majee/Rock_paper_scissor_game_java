# Rock Paper Scissors Game (Java + Maven)

This project is a **console-based Rock • Paper • Scissors game** developed using **Java** and **Maven**.  
It demonstrates Maven project structure, executable JAR creation, and running a Java game from the command line.

---

## 📌 Project Objective

This mini project was created to fulfill the following requirements:

- Use standard **Maven project structure**
- Configure a proper **pom.xml**
- Develop a **console-based Java game**
- Generate an **executable JAR file**
- Run the game using the command line: `java -jar`
- Upload source code and JAR file to **GitHub**

---

## 🛠 Technologies Used

- Java
- Maven
- Git & GitHub

---

##  How the Game Works

- The game runs for **5 rounds**
- Player enters: `rock`, `paper`, or `scissors`
- Computer randomly selects its move
- Scores are updated after each round
- Final winner is displayed
- Option to play again

---

## 💻 Commands Used

### 🔹 Create Maven Project

```bash
mvn archetype:generate -DgroupId=com.game \
-DartifactId=RPSGame \
-DarchetypeArtifactId=maven-archetype-quickstart \
-DinteractiveMode=false
```

### 🔹 Navigate into Project

```bash
cd RPSGame
```

### 🔹 Build the Project (Generate Executable JAR)

```bash
mvn clean package
```

After build, the JAR file is created at:

```
target/RPSGame-1.0.jar
```

### 🔹 Run the Game from Command Line

```bash
java -jar target/RPSGame-1.0.jar
```
