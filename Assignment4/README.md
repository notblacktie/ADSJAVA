# Graph Assignment - BFS and Dijkstra

This project implements BFS and Dijkstra search for a weighted graph using Vertex objects.

## Classes

- Vertex
- WeightedGraph
- Search
- BreadthFirstSearch
- DijkstraSearch
- Main

## Main idea

In the old version, the graph used an Edge class.

In this version, the Edge class is removed.  
Each Vertex stores its own adjacent vertices with weights.

## Algorithms

### Breadth First Search
BFS finds a path by visiting vertices level by level.

### Dijkstra Search
Dijkstra finds the shortest path in a weighted graph.

## Example

The Main class creates a graph of cities and prints:

- Dijkstra shortest path
- BFS path