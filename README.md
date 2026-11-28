# Bus Route Planner

A console program written in Java that finds the fastest route between bus stops using Dijkstra's shortest path algorithm.

## Features

- Stores bus stops and one-way roads with travel times in minutes
- Finds the fastest route between any two stops
- Shows the full path, not just the total time
- Menu that repeats until you type `quit`

## How to run

1. Open a terminal inside the `src` folder.
2. Compile the files:

   ```
   javac *.java
   ```

3. Start the program:

   ```
   java App
   ```

## Example

```
Enter start stop (or quit): Central Market
Enter destination stop: Green Park
Fastest: 25 min
Path: Central Market -> City Hospital -> Green Park
```

## Built with

- Java
- `PriorityQueue` and `HashMap` from the Java standard library