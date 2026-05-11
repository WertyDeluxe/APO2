package ui;

import structures.BST;
import structures.Graph;

import static structures.Graph.BFS;
import static structures.Graph.DFS;

public class Main {
    public static void main(String[] args) {
        BST<Integer> binaryTreeIntegers = new BST<>();
        binaryTreeIntegers.add(50);
        binaryTreeIntegers.add(60);
        binaryTreeIntegers.add(40);
        binaryTreeIntegers.add(45);
        binaryTreeIntegers.add(41);

        Graph grafo = new Graph(5, true);
        grafo.addArista(0,1);
        grafo.addArista(0, 2);
        grafo.addArista(1, 3);
        grafo.addArista(2, 3);
        grafo.addArista(3, 4);

        System.out.println("BFS desde 0:");
        BFS(grafo, 0);

        System.out.println("\nDFS desde 0:");
        DFS(grafo, 0);

        System.out.println(binaryTreeIntegers.inOrder());

        System.out.println(binaryTreeIntegers.search(43));
    }
}