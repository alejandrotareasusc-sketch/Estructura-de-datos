import java.util.*;

public class Grafo2_RedSocial {

    // =========================================================
    // GRAFO 1: Conexiones entre ciudades
    // Dirigido, sin pesos (peso 1.0 por defecto).
    // Representación: LISTAS DE ADYACENCIA (grafo disperso:
    // 7 vértices y 10 aristas; solo se guardan las conexiones
    // que existen y es fácil recorrer los vecinos de cada ciudad).
    // =========================================================
    public static void grafo1Ciudades() {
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
    }

    // =========================================================
    // GRAFO 2: Red social (IG)
    // NO dirigido, sin pesos.
    // Representación: LISTAS DE ADYACENCIA (en una red social
    // cada persona se conecta con pocas de las demás, por lo que
    // una matriz desperdiciaría espacio; además, para ver los
    // amigos de alguien basta recorrer su lista).
    // =========================================================
    public static void main(String[] args) {
        System.out.println("=== GRAFO 2: Red social (IG) ===");

        Nodo<String> sebastian = new Nodo<>(0, "Sebastián");
        Nodo<String> ana       = new Nodo<>(1, "Ana");
        Nodo<String> carlos    = new Nodo<>(2, "Carlos");
        Nodo<String> maria     = new Nodo<>(3, "María");
        Nodo<String> juan      = new Nodo<>(4, "Juan");
        Nodo<String> laura     = new Nodo<>(5, "Laura");
        Nodo<String> pedro     = new Nodo<>(6, "Pedro");
        Nodo<String> andres    = new Nodo<>(7, "Andrés");

        Grafo_LA<String> g = new Grafo_LA<>(false); // no dirigido

        g.agregarNodo(sebastian);
        g.agregarNodo(ana);
        g.agregarNodo(carlos);
        g.agregarNodo(maria);
        g.agregarNodo(juan);
        g.agregarNodo(laura);
        g.agregarNodo(pedro);
        g.agregarNodo(andres);

        // E = {(Sebastián,Ana),(Sebastián,Carlos),(Sebastián,María),
        //      (Ana,Juan),(Carlos,María),(Carlos,Laura),(María,Pedro),
        //      (Laura,Pedro),(Laura,Andrés),(Pedro,Andrés)}
        g.agregarArista(sebastian, ana);
        g.agregarArista(sebastian, carlos);
        g.agregarArista(sebastian, maria);
        g.agregarArista(ana, juan);
        g.agregarArista(carlos, maria);
        g.agregarArista(carlos, laura);
        g.agregarArista(maria, pedro);
        g.agregarArista(laura, pedro);
        g.agregarArista(laura, andres);
        g.agregarArista(pedro, andres);

        g.mostrarGrafo();
        System.out.println("|V| = " + g.cantidadNodos());
        System.out.println();

        // =====================================================
        // ALGORITMO APLICADO: BFS (búsqueda en anchura)
        // Se usa porque recorre por niveles: el nivel indica los
        // "grados de separación" de cada persona respecto a Sebastián
        // y permite hallar el camino con menos conexiones.
        // =====================================================
        System.out.println();
        System.out.println("--- BFS desde Sebastián ---");
        bfs(g, sebastian, andres);
    }

    static void bfs(Grafo_LA<String> g, Nodo<String> inicio, Nodo<String> fin) {
        Map<Nodo<String>, Integer> nivel = new LinkedHashMap<>();
        Map<Nodo<String>, Nodo<String>> padre = new HashMap<>();
        Queue<Nodo<String>> cola = new LinkedList<>();

        nivel.put(inicio, 0);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            Nodo<String> actual = cola.poll();
            for (Grafo_LA.Arista<String> a : g.obtenerVecinos(actual)) {
                Nodo<String> vecino = a.getDestino();
                if (!nivel.containsKey(vecino)) {
                    nivel.put(vecino, nivel.get(actual) + 1);
                    padre.put(vecino, actual);
                    cola.add(vecino);
                }
            }
        }

        // Mostrar por niveles
        int max = Collections.max(nivel.values());
        for (int n = 0; n <= max; n++) {
            List<String> grupo = new ArrayList<>();
            for (Map.Entry<Nodo<String>, Integer> e : nivel.entrySet()) {
                if (e.getValue() == n) grupo.add(e.getKey().getDato());
            }
            System.out.println("Nivel " + n + ": " + String.join(", ", grupo));
        }

        // Camino más corto (en número de conexiones) hasta 'fin'
        LinkedList<String> camino = new LinkedList<>();
        for (Nodo<String> n = fin; n != null; n = padre.get(n)) {
            camino.addFirst(n.getDato());
        }
        System.out.println("Camino más corto " + inicio.getDato() + " -> " + fin.getDato()
                + ": " + String.join(" -> ", camino)
                + " (" + nivel.get(fin) + " conexiones)");
    }
}