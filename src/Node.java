import java.util.ArrayList;
import java.util.List;

public class Node {
    private List<Integer> path;  // Caminho até este nó
    private int depth;           // Profundidade do nó
    private int cost;            // Custo acumulado

    public Node() {
        this.path = new ArrayList<>();
        this.depth = 0;
        this.cost = 0;
    }

    public Node(List<Integer> path, int depth, int cost) {
        this.path = new ArrayList<>(path);
        this.depth = depth;
        this.cost = cost;
    }

    // Gera filho com rótulo k
    public Node gerarFilho(int k) {
        List<Integer> novoPath = new ArrayList<>(this.path);
        novoPath.add(k);
        int novoCusto = this.cost + k;  // Custo da aresta = k
        return new Node(novoPath, this.depth + 1, novoCusto);
    }

    public List<Integer> getPath() {
        return path;
    }

    public int getDepth() {
        return depth;
    }

    public int getCost() {
        return cost;
    }

    public String getPathString() {
        StringBuilder sb = new StringBuilder();
        for (int k : path) {
            sb.append(k);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Node{path=" + getPathString() + ", depth=" + depth + ", cost=" + cost + "}";
    }
}