# Guess The Number (Java)

A simple console-based Java game where the computer picks a random number between **1 and 100**, and you keep guessing until you find the correct number.

The game gives hints after each guess:

- **Cold**: Your guess is far from the answer (more than 10 away)
- **Hot**: Your guess is close (within 10)
- **Right**: You guessed the exact number

## Project Structure

```text
Random-Number-Generator/
|-- GuessTheNumber.java
|-- README.md
```

## Requirements

- Java JDK 8 or higher
- Terminal / Command Prompt / PowerShell

Check Java installation:

```powershell
java -version
javac -version
```

## Run Locally

1. Open terminal in the project folder.
2. Compile the Java file:

```powershell
javac GuessTheNumber.java
```

3. Run the program:

```powershell
java GuessTheNumber
```

## Sample Gameplay

```text
Enter a number between 1 and 100: 30
Cold
Enter a number between 1 and 100: 52
Hot
Enter a number between 1 and 100: 57
You guessed it Right!
```

