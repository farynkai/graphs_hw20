package app;

public class Main {

    public static void main(String[] args) {

        Graph graph = createSampleGraph();

        ConsoleMenu menu = new ConsoleMenu(graph);
        menu.start();

    }

    private static Graph createSampleGraph() {

        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);

        return graph;
    }
}