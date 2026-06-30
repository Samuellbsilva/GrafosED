package menu;

import java.util.List;
import java.util.Scanner;
import bo.GrafoBO;
import dao.GrafoDAO;
import model.Vertice;

public class Menu {

    private final GrafoBO grafoBO;
    private final Scanner scanner;

    public Menu() {
        GrafoDAO grafoDAO = new GrafoDAO();
        grafoBO = new GrafoBO(grafoDAO);
        scanner = new Scanner(System.in);
    }

    public void executar() {
        int opcao;
        do {
            exibirOpcoes();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);
    }

    private void exibirOpcoes() {
        System.out.println("\n========================================");
        System.out.println("   GRAFO - Lista de Adjacencia + DFS");
        System.out.println("========================================");
        System.out.println("[1] Adicionar Vertice");
        System.out.println("[2] Adicionar Aresta");
        System.out.println("[3] Exibir Lista de Adjacencia");
        System.out.println("[4] Executar Busca em Profundidade (DFS)");
        System.out.println("[5] Listar Vertices");
        System.out.println("[0] Sair");
        System.out.println("========================================");
        System.out.print("Opcao: ");
    }

    private int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionarVertice();
                break;
            case 2:
                adicionarAresta();
                break;
            case 3:
                exibirListaAdjacencia();
                break;
            case 4:
                executarDFS();
                break;
            case 5:
                listarVertices();
                break;
            case 0:
                System.out.println("Encerrando o programa.");
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    private void adicionarVertice() {
        System.out.print("Nome do vertice: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("Nome nao pode ser vazio.");
            return;
        }

        if (grafoBO.adicionarVertice(nome)) {
            System.out.println("Vertice '" + nome + "' adicionado com sucesso.");
        } else {
            System.out.println("Vertice '" + nome + "' ja existe.");
        }
    }

    private void adicionarAresta() {
        System.out.print("Vertice de origem: ");
        String origem = scanner.nextLine().trim();
        System.out.print("Vertice de destino: ");
        String destino = scanner.nextLine().trim();

        String erro = grafoBO.adicionarAresta(origem, destino);
        if (erro == null) {
            System.out.println("Aresta entre '" + origem + "' e '" + destino + "' criada com sucesso.");
        } else {
            System.out.println(erro);
        }
    }

    private void exibirListaAdjacencia() {
        System.out.println("\n--- Lista de Adjacencia ---");
        System.out.print(grafoBO.exibirListaAdjacencia());
    }

    private void executarDFS() {
        System.out.print("Vertice inicial para DFS: ");
        String inicio = scanner.nextLine().trim();

        List<String> resultado = grafoBO.executarDFS(inicio);
        if (resultado == null) {
            System.out.println("Vertice '" + inicio + "' nao encontrado.");
            return;
        }

        System.out.println("\n--- Resultado DFS a partir de '" + inicio + "' ---");
        System.out.println("Ordem de visitacao: " + String.join(" -> ", resultado));
        System.out.println("Total de vertices visitados: " + resultado.size());
    }

    private void listarVertices() {
        List<Vertice> vertices = grafoBO.listarVertices();
        if (vertices.isEmpty()) {
            System.out.println("Nenhum vertice cadastrado.");
            return;
        }

        System.out.println("\n--- Vertices cadastrados ---");
        for (Vertice v : vertices) {
            System.out.println("  - " + v.getNome());
        }
        System.out.println("Total: " + vertices.size());
    }

    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.executar();
    }
}
