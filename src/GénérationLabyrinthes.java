import algorithms.Kruskal;
import algorithms.MazeDFS;
import algorithms.Prim;
import graph.Edge;
import graph.Graph;
import graph.GridGraphFactory;
import maze.Maze;

import java.util.List;

public class GénérationLabyrinthes {

    public static void main(String[] args) {
        Graph graph = GridGraphFactory.generate(10, 15, 42L);
        List<Edge> dfsEdges = MazeDFS.generate(graph, 1L);
        List<Edge> primEdges = Prim.computeMST(graph);
        List<Edge> kruskalEdges = Kruskal.computeMST(graph);

        displayMaze("DFS", graph, dfsEdges);
        displayMaze("Prim", graph, primEdges);
        displayMaze("Kruskal", graph, kruskalEdges);

        int primWeight = totalWeight(primEdges);
        int kruskalWeight = totalWeight(kruskalEdges);

        if (primWeight != kruskalWeight) {
            System.out.println("Prim et Kruskal ont produit des poids totaux différents.");
        }


        System.out.println("Poids total MST (Prim et Kruskal) : " + primWeight);
    }


    private static void displayMaze(String algorithm, Graph graph, List<Edge> edges) {
        Maze maze = Maze.fromEdges(graph.getRows(), graph.getCols(), edges);
        System.out.println(algorithm + " — labyrinthe parfait : " + maze.isPerfectMaze());
        maze.display();
    }



    private static int totalWeight(List<Edge> edges) {
        int total = 0;

        for (Edge edge : edges) {
            total += edge.getWeight();
        }

        return total;
    }


}
