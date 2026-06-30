# TrabalhoED2 — Grafo com Lista de Adjacência e Busca em Profundidade (DFS)

Demonstração pedagógica em Java puro (sem frameworks) que implementa um **Grafo não-direcionado** utilizando **Lista de Adjacência** e o algoritmo de **Busca em Profundidade (DFS)** via recursão.

## Estrutura do Projeto

```
src/
├── model/
│   └── Vertice.java          # Entidade que representa um vértice do grafo
├── dao/
│   └── GrafoDAO.java          # Armazenamento em memória da lista de adjacência
├── bo/
│   └── GrafoBO.java           # Lógica de negócio, validações e algoritmo DFS
└── menu/
    └── Menu.java              # Menu interativo no terminal (classe principal)
```

## Arquitetura

O projeto segue uma separação em **4 camadas** com responsabilidades bem definidas:

| Camada | Classe | Responsabilidade |
|--------|--------|-----------------|
| **Model** | `Vertice` | Entidade imutável identificada por nome (`String`) |
| **DAO** | `GrafoDAO` | CRUD de vértices e arestas em memória via `LinkedHashMap` |
| **BO** | `GrafoBO` | Validações de negócio e implementação do DFS recursivo |
| **Menu** | `Menu` | Interface com o usuário via terminal (`Scanner`) |

## Funcionalidades

- Adicionar vértices ao grafo
- Criar arestas bidirecionais entre vértices
- Exibir a lista de adjacência completa
- Executar Busca em Profundidade (DFS) a partir de qualquer vértice
- Listar todos os vértices cadastrados

## Como Executar

### Via NetBeans

1. Abra o NetBeans e vá em **File → Open Project**
2. Selecione a pasta `TrabalhoED2`
3. Pressione **F6** para compilar e executar

### Via Terminal

```bash
javac -d out -sourcepath src src/menu/Menu.java
java -cp out menu.Menu
```

## Exemplo de Uso

```
========================================
   GRAFO - Lista de Adjacencia + DFS
========================================
[1] Adicionar Vertice
[2] Adicionar Aresta
[3] Exibir Lista de Adjacencia
[4] Executar Busca em Profundidade (DFS)
[5] Listar Vertices
[0] Sair
========================================
Opcao: 1
Nome do vertice: A
Vertice 'A' adicionado com sucesso.
```

Adicionando os vértices **A, B, C, D** e as arestas **A-B, A-C, B-D, C-D**:

```
--- Lista de Adjacencia ---
A -> B, C
B -> A, D
C -> A, D
D -> B, C

--- Resultado DFS a partir de 'A' ---
Ordem de visitacao: A -> B -> D -> C
Total de vertices visitados: 4
```

## Tecnologias

- **Java 17+**
- **Coleções nativas**: `LinkedHashMap`, `ArrayList`, `LinkedHashSet`
- Sem frameworks, sem banco de dados, sem dependências externas

## Decisões Técnicas

- **`LinkedHashMap`** na lista de adjacência para preservar a ordem de inserção dos vértices
- **`LinkedHashSet`** no DFS para garantir resultado determinístico (mesma entrada → mesma saída)
- **Arestas bidirecionais**: ao criar uma aresta A-B, a aresta B-A é inserida automaticamente
- **Validações no BO**: self-loop, duplicata de aresta e vértice inexistente são tratados antes de chegar ao DAO
