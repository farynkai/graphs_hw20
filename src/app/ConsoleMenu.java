package app;

import java.util.Scanner;

public class ConsoleMenu {

    private final Graph graph;
    private final Scanner scanner;

    public ConsoleMenu(Graph graph) {
        this.graph = graph;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        boolean running = true;

        while (running) {

            printMenu();

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1:
                    graph.printGraph();
                    break;

                case 2:
                    addVertex();
                    break;

                case 3:
                    addEdge();
                    break;

                case 4:
                    removeVertex();
                    break;

                case 5:
                    removeEdge();
                    break;

                case 6:
                    checkVertex();
                    break;

                case 7:
                    checkEdge();
                    break;

                case 8:
                    running = false;
                    System.out.println("Program finished.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private void printMenu() {

        System.out.println("========== GRAPH MENU ==========");
        System.out.println("1. Show graph");
        System.out.println("2. Add vertex");
        System.out.println("3. Add edge");
        System.out.println("4. Remove vertex");
        System.out.println("5. Remove edge");
        System.out.println("6. Check vertex");
        System.out.println("7. Check edge");
        System.out.println("8. Exit");
        System.out.println();
    }

    private void addVertex() {

        int vertex = readInt("Enter vertex: ");

        graph.addVertex(vertex);

        System.out.println("Vertex added.");
    }

    private void addEdge() {

        int source = readInt("Enter source vertex: ");
        int destination = readInt("Enter destination vertex: ");

        try {

            graph.addEdge(source, destination);

            System.out.println("Edge added.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }
    }

    private void removeVertex() {

        int vertex = readInt("Enter vertex: ");

        if (graph.removeVertex(vertex)) {
            System.out.println("Vertex removed.");
        } else {
            System.out.println("Vertex not found.");
        }

    }

    private void removeEdge() {

        int source = readInt("Enter source vertex: ");
        int destination = readInt("Enter destination vertex: ");

        if (graph.removeEdge(source, destination)) {
            System.out.println("Edge removed.");
        } else {
            System.out.println("Edge not found.");
        }
    }

    private void checkVertex() {

        int vertex = readInt("Enter vertex: ");

        if (graph.hasVertex(vertex)) {
            System.out.println("Vertex exists.");
        } else {
            System.out.println("Vertex does not exist.");
        }
    }

    private void checkEdge() {

        int source = readInt("Enter source vertex: ");
        int destination = readInt("Enter destination vertex: ");

        if (graph.hasEdge(source, destination)) {
            System.out.println("Edge exists.");
        } else {
            System.out.println("Edge does not exist.");
        }
    }

    private int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                scanner.nextLine();

                return value;
            }

            System.out.println("Please enter a valid integer.");

            scanner.nextLine();
        }
    }
}
