# Dumb Path Finder

A simple maze pathfinding visualization using recursive depth-first search.

## Example Output

```
Path found!

# E # # # # # # # # # # # # # # # # # # # # # # # # # # # # 
# · · · · · · · # · · · · · · · # · · · · · · · # x x x x # 
#   # # # # # · # · # # # # # · # · # # # # # · # x # # x # 
#             · · · x x x x x · · · x x x x x · · · x x x # 
# # # # # # # # # x # # # # # # # # # # # # # # # · # # # # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# x # # # # # # # # # # # # # # # # # # # # # # # # # # · # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# # # # # # # # # x # # # # # # # # # # # # # # # · # # # # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# x # # # # # # # # # # # # # # # # # # # # # # # # # # · # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# # # # # # # # # x # # # # # # # # # # # # # # # · # # # # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# x # # # # # # # # # # # # # # # # # # # # # # # # # # · # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# # # # # # # # # x # # # # # # # # # # # # # # # · # # # # 
# x x x x x x x x x x x x x x x x x x x x x x x x · · · · # 
# x # # # # # # # # # # # # # # # # # # # # # # # # # # · # 
# x x x x x x x x · · · · · · · · · · · · · · · · · · · · # 
# # # # # # # # # · # # # # # # # # # # # # # # #   # # # # 
# · · · · · · · · ·                                       # 
# S # # # # # # # # # # # # # # # # # # # # # # # # # # # # 
```

Legend:
- `E` - Exit (target)
- `S` - Start point
- `·` - Path found from start to exit
- `x` - Explored cells (visited but not on final path)
- `#` - Walls

## How It Works

This is a **simple recursive depth-first search (DFS)** implementation. It explores the maze by trying directions in order (up, right, down, left) and recursively following each path until it either:
- Finds the exit, or
- Hits a dead end and backtracks

**Important:** This algorithm finds **the first path**, not necessarily the shortest path. It will always explore in the same direction order, so the path found depends on the search order, not on optimality.

## Running

```bash
./gradlew run
```

The program visualizes the search process in real-time with a 100ms delay between steps.

