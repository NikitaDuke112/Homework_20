public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        // add vertex
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);

        // add edges
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);

        System.out.println("Graph after add vertex and edge: ");
        graph.printGraph();

        // check empty
        System.out.println("Has vertex 2? " + graph.hasVertex(2));
        System.out.println("Has edge between 1 and 2? " + graph.hasEdge(1, 2));

        // delete edges
        graph.removeEdge(1, 2);
        System.out.println("Graph after delete edge between 1 and 2? ");
        graph.printGraph();

        // delete vertex
        graph.removeVertex(2);
        System.out.println("Graph after remove vertex 2 :");
        graph.printGraph();

    }
}
