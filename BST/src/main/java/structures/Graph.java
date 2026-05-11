package structures;

import java.util.*;

public class Graph {
    private int numVertices;
    private List<List<Integer>> adjList; // adjList.get(u) = lista de vecinos de u

    // Si esDirigido == true, agregamos aristas solo u -> v
    // Si esDirigido == false, agregamos u -> v y v -> u
    private boolean esDirigido;

    public Graph(int numVertices, boolean esDirigido) {
        this.numVertices = numVertices;
        this.esDirigido = esDirigido;
        this.adjList = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addArista(int u, int v) {
        adjList.get(u).add(v);
        if (!esDirigido) {
            adjList.get(v).add(u);
        }
    }

    public List<Integer> getVecinos(int u) {
        return adjList.get(u);
    }

    public int getNumVertices() {
        return numVertices;
    }

    public static void BFS(Graph g, int origen) {
        boolean[] visitado = new boolean[g.getNumVertices()];
        Queue<Integer> cola = new LinkedList<>();

        visitado[origen] = true;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.println("Visito: " + actual);

            for (int vecino : g.getVecinos(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
    }

    public static void DFS(Graph g, int origen) {
        boolean[] visitado = new boolean[g.getNumVertices()];
        DFSVisit(g, origen, visitado);
    }

    private static void DFSVisit(Graph g, int actual, boolean[] visitado) {
        visitado[actual] = true;
        System.out.println("Visito: " + actual);

        for (int vecino : g.getVecinos(actual)) {
            if (!visitado[vecino]) {
                DFSVisit(g, vecino, visitado);
            }
        }
    }
}
