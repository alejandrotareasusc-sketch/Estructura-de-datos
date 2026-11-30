import java.util.*;

public class Grafo1_Ciudades {

    // =========================================================
    // GRAFO 1: Conexiones entre ciudades
    // Dirigido, sin pesos (peso 1.0 por defecto).
    // Representación: LISTAS DE ADYACENCIA (grafo disperso:
    // 7 vértices y 10 aristas; solo se guardan las conexiones
    // que existen y es fácil recorrer los vecinos de cada ciudad).
    // =========================================================
    public static void main(String[] args) {
        System.out.println("=== GRAFO 1: Conexiones entre ciudades ===");

        Nodo<String> cali    = new Nodo<>(0, "Cali");
        Nodo<String> palmira = new Nodo<>(1, "Palmira");
        Nodo<String> buga    = new Nodo<>(2, "Buga");
        Nodo<String> tulua   = new Nodo<>(3, "Tuluá");
        Nodo<String> pereira = new Nodo<>(4, "Pereira");
        Nodo<String> armenia = new Nodo<>(5, "Armenia");
        Nodo<String> popayan = new Nodo<>(6, "Popayán");

        Grafo_LA<String> g = new Grafo_LA<>(true); // dirigido

        g.agregarNodo(cali);
        g.agregarNodo(palmira);
        g.agregarNodo(buga);
        g.agregarNodo(tulua);
        g.agregarNodo(pereira);
        g.agregarNodo(armenia);
        g.agregarNodo(popayan);

        // E = {(Cali,Palmira),(Palmira,Buga),(Cali,Buga),(Buga,Tuluá),
        //      (Cali,Tuluá),(Tuluá,Pereira),(Cali,Pereira),
        //      (Pereira,Armenia),(Cali,Popayán),(Armenia,Popayán)}
        g.agregarArista(cali, palmira);
        g.agregarArista(palmira, buga);
        g.agregarArista(cali, buga);
        g.agregarArista(buga, tulua);
        g.agregarArista(cali, tulua);
        g.agregarArista(tulua, pereira);
        g.agregarArista(cali, pereira);
        g.agregarArista(pereira, armenia);
        g.agregarArista(cali, popayan);
        g.agregarArista(armenia, popayan);

        // En la figura, Tuluá-Pereira tiene flecha en ambos sentidos.
        // Si se desea reflejarlo, descomentar:
        // g.agregarArista(pereira, tulua);

        g.mostrarGrafo();
        System.out.println("|V| = " + g.cantidadNodos());
        System.out.println();

        // =====================================================
        // ALGORITMO APLICADO: DFS (búsqueda en profundidad)
        // Se usa porque explora cada ruta hasta el final antes de
        // retroceder, lo que permite recorrer el grafo y hallar el
        // camino más largo desde un nodo (Cali).
        // =====================================================
        System.out.println();
        System.out.println("--- DFS desde Cali ---");

        List<String> orden = new ArrayList<>();
        dfs(g, cali, new HashSet<>(), orden);
        System.out.println("Orden de recorrido DFS: " + String.join(" -> ", orden));

        List<Nodo<String>> mejor = new ArrayList<>();
        caminoMasLargo(g, cali, new ArrayList<>(), mejor);
        List<String> nombres = new ArrayList<>();
        for (Nodo<String> n : mejor) nombres.add(n.getDato());
        System.out.println("Camino más largo desde Cali: " + String.join(" -> ", nombres)
                + " (" + (mejor.size() - 1) + " aristas)");
    }

    // DFS recursivo: visita un vecino y baja hasta el fondo antes de retroceder
    static void dfs(Grafo_LA<String> g, Nodo<String> actual,
                    Set<Nodo<String>> visitados, List<String> orden) {
        visitados.add(actual);
        orden.add(actual.getDato());
        for (Grafo_LA.Arista<String> a : g.obtenerVecinos(actual)) {
            if (!visitados.contains(a.getDestino())) {
                dfs(g, a.getDestino(), visitados, orden);
            }
        }
    }

    // Camino simple más largo desde un nodo (DFS con retroceso)
    static void caminoMasLargo(Grafo_LA<String> g, Nodo<String> actual,
                               List<Nodo<String>> camino, List<Nodo<String>> mejor) {
        camino.add(actual);
        if (camino.size() > mejor.size()) {
            mejor.clear();
            mejor.addAll(camino);
        }
        for (Grafo_LA.Arista<String> a : g.obtenerVecinos(actual)) {
            if (!camino.contains(a.getDestino())) {
                caminoMasLargo(g, a.getDestino(), camino, mejor);
            }
        }
        camino.remove(camino.size() - 1);
    }
}