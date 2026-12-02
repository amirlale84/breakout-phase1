# Breakout Game — Phase 1

A Java implementation of the classic **Breakout** game, developed as an Object-Oriented Programming project using **ACM Graphics**.

The project follows an **MVC-inspired architecture**, separating the game model, rendering, and game-control logic.

## Features

- Paddle movement using the left and right arrow keys
- Ball launch using `Space`
- Collision detection with walls, paddle, and bricks
- Angle-based ball reflection from the paddle
- Brick destruction and score calculation
- Three-life system
- Game states:
  - Ready
  - Running
  - Paused
  - Victory
  - Game Over
- Game restart using `R`
- High-score tracking during the current program execution

## Controls

| Key | Action |
|---|---|
| `←` / `→` | Move paddle |
| `Space` | Launch ball |
| `P` | Pause / Resume |
| `R` | Restart game |

## Project Structure

```text
breakout-phase1/
├── lib/
│   └── acm.jar
├── src/
│   ├── controller/
│   │   └── GameEngine.java
│   ├── model/
│   │   ├── Ball.java
│   │   ├── Brick.java
│   │   ├── GameState.java
│   │   └── Paddle.java
│   ├── util/
│   │   ├── Constants.java
│   │   ├── HighScoreStorage.java
│   │   └── InMemoryScoreStorage.java
│   └── view/
│       └── BreakoutCanvas.java
├── .gitignore
└── README.md
```

## Architecture

### Controller

**`GameEngine`**

Responsible for coordinating the game, including:

- Initializing the game
- Handling keyboard input
- Updating the game state
- Moving game objects
- Collision detection
- Score and life management
- Coordinating the model and view

### Model

- **`Ball`** — stores and manages the ball's position and movement.
- **`Paddle`** — represents the player-controlled paddle.
- **`Brick`** — represents individual bricks.
- **`GameState`** — represents the current state of the game.

### View

**`BreakoutCanvas`**

Responsible for drawing the game elements and displaying the game visually.

### Utilities

- **`Constants`** — stores game configuration and constant values.
- **`HighScoreStorage`** — defines the interface for high-score storage.
- **`InMemoryScoreStorage`** — provides an in-memory implementation of high-score storage.

## Requirements

- Java Development Kit (JDK)
- ACM Graphics library

Place the ACM library provided for the course at:

```text
lib/acm.jar
```

## How to Run

### Using an IDE

1. Clone or download the repository.
2. Place the course-provided ACM library at `lib/acm.jar`.
3. Open the project in a Java IDE such as IntelliJ IDEA.
4. Mark the `src` directory as a **Sources Root**.
5. Add `lib/acm.jar` to the project's classpath as a library.
6. Run:

```text
controller.GameEngine
```

The `GameEngine` class contains the `main` method and starts the game.

### Command Line

After configuring the ACM library in the classpath, compile the source files and run:

```text
controller.GameEngine
```

The exact classpath syntax may vary depending on the operating system.

## High Score

The high score is currently stored using `InMemoryScoreStorage`.

This means the high score is maintained while the program is running, but it is **not persisted after the application is closed**.

## Technologies

- Java
- ACM Graphics
- Object-Oriented Programming
- MVC-inspired Architecture

## Project Status

This repository contains the **Phase 1** implementation of the Breakout game.
