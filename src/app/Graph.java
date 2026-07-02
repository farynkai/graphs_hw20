package app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {

    private final Map<Integer, Set<Integer>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addVertex(int vertex) {
        adjacencyList.putIfAbsent(vertex, new HashSet<>());
    }

    public void addEdge(int source, int destination) {

        if (!hasVertex(source) || !hasVertex(destination)) {
            throw new IllegalArgumentException(
                    "Both vertices must exist before adding an edge.");
        }

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);
    }

    public boolean removeVertex(int vertex) {

        if (!hasVertex(vertex)) {
            return false;
        }

        for (Integer neighbour : adjacencyList.get(vertex)) {
            adjacencyList.get(neighbour).remove(vertex);
        }

        adjacencyList.remove(vertex);

        return true;
    }

    public boolean removeEdge(int source, int destination) {

        if (!hasVertex(source) || !hasVertex(destination)) {
            return false;
        }

        boolean removed = adjacencyList.get(source).remove(destination);
        adjacencyList.get(destination).remove(source);

        return removed;
    }

    public boolean hasVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination) {

        if (!hasVertex(source) || !hasVertex(destination)) {
            return false;
        }

        return adjacencyList.get(source).contains(destination);
    }

    public void printGraph() {

        if (adjacencyList.isEmpty()) {
            System.out.println("Graph is empty.");
            return;
        }

        System.out.println("\nCurrent graph:");

        for (Map.Entry<Integer, Set<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}