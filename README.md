# Checkers

A two-player checkers game in Java that runs in the terminal.

## The Problem
When I want to play checkers with friends but don't have a physical board, the only alternatives are apps that require downloads or accounts. I enjoy board games and want them to be easy to play anywhere, without sign-ups. 

## How It Works
`Main` runs the turn loop. It reads a line, uses `InputParser` to turn text like `c3 d4` into row and column numbers, and asks `MoveValidator` whether the move is legal. `MoveValidator` also builds the list of every legal move for the current player, which powers forced captures, win detection, and move highlighting. `Board` holds the 8x8 grid and prints it, and `Piece` stores a checker's color and whether it is a king. 

![System Diagram](docs/system-diagram.drawio.png)

## Tech Stack 
- Java (JDK 27)
- Java standard library only (`IO.readln`, `ArrayList`, `String`, `Math`)
- Git and GitHub, VS Code
- No data storage; the game state lives in memory

## Setup
1. Install a recent JDK (tested with JDK 27). The project uses `IO.readln`, which needs JDK 25 or newer. 
2. Clone the repo and run it: 

```
git clone https://github.com/ShreeyansD/Checkers.git
cd Checkers/src
java Main.java
```

## How to Play
- Enter a move as `from to`, for example `c3 d4`. Red moves first.
- `moves c3` shows the legal destinations for the piece on c3 without using your turn. 
- Captures are forced: if you can jump, you must.
- Multi-jumps are entered one hop at a time. If the same piece can jump again, it stays your turn and you must keep jumping with that piece. 
- A piece that reaches the far row becomes a king (shown as `R` or `B`).
- `draw` offers a draw; the other player types `accept` or `decline`. 
- `quit` exits. 

## Example
Red asks for the legal moves of a piece, then plays one: 

```
   a b c d e f g h
 8   b   b   b   b 
 7 b   b   b   b   
 6   b   b   b   b 
 5 .   .   .   .   
 4   .   .   .   . 
 3 r   r   r   r   
 2   r   r   r   r 
 1 r   r   r   r   
Red's move: moves c3
b4, d4
   a b c d e f g h
 8   b   b   b   b 
 7 b   b   b   b   
 6   b   b   b   b 
 5 .   .   .   .   
 4   .   .   .   . 
 3 r   r   r   r   
 2   r   r   r   r 
 1 r   r   r   r   
Red's move: c3 d4
   a b c d e f g h
 8   b   b   b   b 
 7 b   b   b   b   
 6   b   b   b   b 
 5 .   .   .   .   
 4   .   r   .   . 
 3 r   .   r   r   
 2   r   r   r   r 
 1 r   r   r   r   
Black's move: 
```

## Roadmap
- [x] Board display with coordinates
- [x] Move input parsing
- [x] Diagonal movement and alternating turns
- [x] Captures and forced captures
- [x] Multi-jump chains
- [x] Kings (promotion and backwards movement)
- [x] Rejection of illegal moves
- [x] Win detection
- [x] Legal move highlighting
- [x] Draw offers
- [ ] Undo move
- [ ] Checkers bot 
- [ ] Automatic draw detection 

## Demo
[(link to video)](https://drive.google.com/file/d/1DQ3UCNuFom47AuUWbXvhHtaR0Y7lLAok/view?usp=sharing)