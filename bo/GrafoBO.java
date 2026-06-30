package bo;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import dao.GrafoDAO;
import model.Vertice;

public class GrafoBO {

    private final GrafoDAO grafoDAO;

    public GrafoBO(GrafoDAO grafoDAO) {
        this.grafoDAO = grafoDAO;
    }

    public boolean adicionarVertice(String nome) {
        Vertice vertice = new Vertice(nome);
        if (grafoDAO.verticeExiste(vertice)) {
            return false;
        }
        grafoDAO.adicionarVertice(vertice);
        return true;
    }

    public String adicionarAresta(String nomeOrigem, String nomeDestino) {
        Vertice origem = new Vertice(nomeOrigem);
        Vertice destino = new Vertice(nomeDestino);

        if (!grafoDAO.verticeExiste(origem)) {
            return "Vertice '" + nomeOrigem + "' nao encontrado.";
        }
        if (!grafoDAO.verticeExiste(destino)) {
            return "Vertice '" + nomeDestino + "' nao encontrado.";
        }
        if (origem.equals(destino)) {
            return "Nao e permitido criar aresta de um vertice para ele mesmo.";
        }
        if (grafoDAO.arestaExiste(origem, destino)) {
            return "Aresta entre '" + nomeOrigem + "' e '" + nomeDestino + "' ja existe.";
        }

        grafoDAO.adicionarAresta(origem, destino);
        return null;
    }

    public List<String> executarDFS(String nomeInicio) {
        Vertice inicio = new Vertice(nomeInicio);
        if (!grafoDAO.verticeExiste(inicio)) {
            return null;
        }

        Set<Vertice> visitados = new LinkedHashSet<>();
        dfsRecursivo(inicio, visitados);

        List<String> resultado = new ArrayList<>();
        for (Vertice v : visitados) {
            resultado.add(v.getNome());
        }
        return resultado;
    }

    private void dfsRecursivo(Vertice atual, Set<Vertice> visitados) {
        visitados.add(atual);

        for (Vertice vizinho : grafoDAO.obterVizinhos(atual)) {
            if (!visitados.contains(vizinho)) {
                dfsRecursivo(vizinho, visitados);
            }
        }
    }

    public List<Vertice> listarVertices() {
        return grafoDAO.obterTodosVertices();
    }

    public String exibirListaAdjacencia() {
        List<Vertice> vertices = grafoDAO.obterTodosVertices();
        if (vertices.isEmpty()) {
            return "Grafo vazio.";
        }

        StringBuilder sb = new StringBuilder();
        for (Vertice vertice : vertices) {
            sb.append(vertice.getNome()).append(" -> ");
            List<Vertice> vizinhos = grafoDAO.obterVizinhos(vertice);
            if (vizinhos.isEmpty()) {
                sb.append("(sem vizinhos)");
            } else {
                for (int i = 0; i < vizinhos.size(); i++) {
                    sb.append(vizinhos.get(i).getNome());
                    if (i < vizinhos.size() - 1) {
                        sb.append(", ");
                    }
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
