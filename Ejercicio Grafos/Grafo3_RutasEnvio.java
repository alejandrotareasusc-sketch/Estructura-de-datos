import java.util.*;

public class Grafo3_RutasEnvio {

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
    public static void grafo2RedSocial() {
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
    }

    // =========================================================
    // GRAFO 3: Rutas de envío y precios (en miles de pesos)
    // Dirigido, ponderado.
    // Representación: MATRIZ DE ADYACENCIA (el grafo es pequeño y
    // la consulta del precio entre dos ciudades es directa, O(1):
    // matriz[origen][destino]).
    // =========================================================
    public static void main(String[] args) {
        System.out.println("=== GRAFO 3: Rutas de envío y precios ===");

        Nodo<String> cali    = new Nodo<>(0, "Cali");
        Nodo<String> palmira = new Nodo<>(1, "Palmira");
        Nodo<String> buga    = new Nodo<>(2, "Buga");
        Nodo<String> tulua   = new Nodo<>(3, "Tuluá");
        Nodo<String> pereira = new Nodo<>(4, "Pereira");
        Nodo<String> armenia = new Nodo<>(5, "Armenia");
        Nodo<String> popayan = new Nodo<>(6, "Popayán");

        Grafo_MA<String> g = new Grafo_MA<>(true); // dirigido

        g.agregarNodo(cali);
        g.agregarNodo(palmira);
        g.agregarNodo(buga);
        g.agregarNodo(tulua);
        g.agregarNodo(pereira);
        g.agregarNodo(armenia);
        g.agregarNodo(popayan);

        // E = {(Cali,Palmira,5),(Palmira,Buga,7),(Cali,Buga,8),
        //      (Buga,Tuluá,6),(Cali,Pereira,10),(Buga,Pereira,9),
        //      (Tuluá,Pereira,5),(Pereira,Armenia,4),
        //      (Cali,Armenia,12),(Armenia,Popayán,7),(Cali,Popayán,15)}
        g.agregarArista(cali, palmira, 5);
        g.agregarArista(palmira, buga, 7);
        g.agregarArista(cali, buga, 8);
        g.agregarArista(buga, tulua, 6);
        g.agregarArista(cali, pereira, 10);
        g.agregarArista(buga, pereira, 9);
        g.agregarArista(tulua, pereira, 5);
        g.agregarArista(pereira, armenia, 4);
        g.agregarArista(cali, armenia, 12);
        g.agregarArista(armenia, popayan, 7);
        g.agregarArista(cali, popayan, 15);

        g.mostrarGrafo();
        System.out.println("|V| = " + g.cantidadNodos());

        // Consultas de ejemplo
        System.out.println("Precio Cali -> Armenia: $"
                + g.obtenerPeso(cali, armenia) + "k");
        System.out.println("¿Existe ruta directa Tuluá -> Popayán? "
                + g.existeArista(tulua, popayan));

        // =====================================================
        // ALGORITMO APLICADO: Dijkstra
        // Se usa porque las aristas tienen precio: encuentra el
        // camino de costo mínimo desde un origen (Cali) a cada ciudad.
        // =====================================================
        System.out.println();
        System.out.println("--- Dijkstra desde Cali ---");
        dijkstra(g, cali, tulua);
    }

    static void dijkstra(Grafo_MA<String> g, Nodo<String> origen, Nodo<String> destino) {
        List<Nodo<String>> nodos = g.obtenerNodos();
        int n = nodos.size();
        double[] dist = new double[n];
        int[] previo = new int[n];
        boolean[] visitado = new boolean[n];

        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(previo, -1);
        dist[nodos.indexOf(origen)] = 0;

        for (int k = 0; k < n; k++) {
            // elegir el no visitado con menor distancia
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visitado[i] && (u == -1 || dist[i] < dist[u])) u = i;
            }
            if (u == -1 || dist[u] == Double.POSITIVE_INFINITY) break;
            visitado[u] = true;

            // relajar aristas que salen de u
            for (int v = 0; v < n; v++) {
                double peso = g.obtenerPeso(nodos.get(u), nodos.get(v));
                if (peso != Double.POSITIVE_INFINITY && dist[u] + peso < dist[v]) {
                    dist[v] = dist[u] + peso;
                    previo[v] = u;
                }
            }
        }

        // Costo mínimo hacia cada ciudad
        for (int i = 0; i < n; i++) {
            System.out.println(origen.getDato() + " -> " + nodos.get(i).getDato()
                    + ": $" + dist[i] + "k  | ruta: " + ruta(nodos, previo, i));
        }

        int d = nodos.indexOf(destino);
        System.out.println("Ruta más barata " + origen.getDato() + " -> " + destino.getDato()
                + ": " + ruta(nodos, previo, d) + " (costo $" + dist[d] + "k)");
    }

    static String ruta(List<Nodo<String>> nodos, int[] previo, int destino) {
        LinkedList<String> camino = new LinkedList<>();
        for (int i = destino; i != -1; i = previo[i]) {
            camino.addFirst(nodos.get(i).getDato());
        }
        return String.join(" -> ", camino);
    }
}