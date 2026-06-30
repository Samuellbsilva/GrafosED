package dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Vertice;

public class GrafoDAO {

    private final Map<Vertice, List<Vertice>> listaAdjacencia;

    public GrafoDAO() {
        listaAdjacencia = new LinkedHashMap<>();
    }

    public boolean verticeExiste(Vertice vertice) {
        return listaAdjacencia.containsKey(vertice);
    }

    public void adicionarVertice(Vertice vertice) {
        listaAdjacencia.putIfAbsent(vertice, new ArrayList<>());
    }

    public void adicionarAresta(Vertice origem, Vertice destino) {
        listaAdjacencia.get(origem).add(destino);
        listaAdjacencia.get(destino).add(origem);
    }

    public List<Vertice> obterVizinhos(Vertice vertice) {
        return listaAdjacencia.getOrDefault(vertice, new ArrayList<>());
    }

    public List<Vertice> obterTodosVertices() {
        return new ArrayList<>(listaAdjacencia.keySet());
    }

    public boolean arestaExiste(Vertice origem, Vertice destino) {
        if (!verticeExiste(origem)) return false;
        return listaAdjacencia.get(origem).contains(destino);
    }
}
