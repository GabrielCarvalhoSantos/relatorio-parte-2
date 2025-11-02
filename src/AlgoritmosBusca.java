import java.util.*;

public class AlgoritmosBusca {
    private static final int PROFUNDIDADE_ALVO = 10;
    private static final int[] ORDEM_FILHOS = {0, 1, 2, 3, 4};

    // BFS - Busca em Largura
    public static MetricasBusca bfs(String codigoAlvo, Integer custoAlvo) {
        MetricasBusca metricas = new MetricasBusca();
        long inicio = System.currentTimeMillis();

        Queue<Node> fila = new LinkedList<>();
        Node raiz = new Node();
        fila.add(raiz);
        metricas.incrementarNosGerados();

        while (!fila.isEmpty()) {
            Node atual = fila.poll();
            metricas.incrementarNosExpandidos();

            // Verifica se chegou na profundidade alvo
            if (atual.getDepth() == PROFUNDIDADE_ALVO) {
                if (codigoAlvo != null && custoAlvo != null) {
                    // Objetivo A: código e custo específicos
                    if (atual.getPathString().equals(codigoAlvo) && atual.getCost() == custoAlvo) {
                        metricas.setSucesso(true);
                        metricas.setProfundidade(atual.getDepth());
                        metricas.setCusto(atual.getCost());
                        metricas.setCaminhoEncontrado(atual.getPathString());
                        break;
                    }
                } else {
                    // Objetivo B: qualquer nó na profundidade 10 (primeiro encontrado)
                    metricas.setSucesso(true);
                    metricas.setProfundidade(atual.getDepth());
                    metricas.setCusto(atual.getCost());
                    metricas.setCaminhoEncontrado(atual.getPathString());
                    break;
                }
            }

            // Expande filhos se ainda não chegou na profundidade alvo
            if (atual.getDepth() < PROFUNDIDADE_ALVO) {
                for (int k : ORDEM_FILHOS) {
                    Node filho = atual.gerarFilho(k);
                    fila.add(filho);
                    metricas.incrementarNosGerados();
                }
            }
        }

        metricas.setTempoMs(System.currentTimeMillis() - inicio);
        return metricas;
    }

    // DFS - Busca em Profundidade
    public static MetricasBusca dfs(String codigoAlvo, Integer custoAlvo, boolean ordemInversa) {
        MetricasBusca metricas = new MetricasBusca();
        long inicio = System.currentTimeMillis();

        Stack<Node> pilha = new Stack<>();
        Node raiz = new Node();
        pilha.push(raiz);
        metricas.incrementarNosGerados();

        int[] ordem = ordemInversa ? new int[]{4, 3, 2, 1, 0} : ORDEM_FILHOS;

        while (!pilha.isEmpty()) {
            Node atual = pilha.pop();
            metricas.incrementarNosExpandidos();

            // Verifica se chegou na profundidade alvo
            if (atual.getDepth() == PROFUNDIDADE_ALVO) {
                if (codigoAlvo != null && custoAlvo != null) {
                    // Objetivo A
                    if (atual.getPathString().equals(codigoAlvo) && atual.getCost() == custoAlvo) {
                        metricas.setSucesso(true);
                        metricas.setProfundidade(atual.getDepth());
                        metricas.setCusto(atual.getCost());
                        metricas.setCaminhoEncontrado(atual.getPathString());
                        break;
                    }
                } else {
                    // Objetivo B: primeiro nó encontrado
                    metricas.setSucesso(true);
                    metricas.setProfundidade(atual.getDepth());
                    metricas.setCusto(atual.getCost());
                    metricas.setCaminhoEncontrado(atual.getPathString());
                    break;
                }
            }

            // Expande filhos (ordem reversa para manter ordem correta na pilha)
            if (atual.getDepth() < PROFUNDIDADE_ALVO) {
                for (int i = ordem.length - 1; i >= 0; i--) {
                    Node filho = atual.gerarFilho(ordem[i]);
                    pilha.push(filho);
                    metricas.incrementarNosGerados();
                }
            }
        }

        metricas.setTempoMs(System.currentTimeMillis() - inicio);
        return metricas;
    }

    // IDDFS - Busca em Profundidade Iterativa
    public static MetricasBusca iddfs(String codigoAlvo, Integer custoAlvo) {
        MetricasBusca metricas = new MetricasBusca();
        long inicio = System.currentTimeMillis();

        for (int limiteProf = 0; limiteProf <= PROFUNDIDADE_ALVO; limiteProf++) {
            MetricasBusca resultadoDLS = dls(new Node(), codigoAlvo, custoAlvo, limiteProf, metricas);
            if (resultadoDLS.isSucesso()) {
                metricas.setSucesso(true);
                metricas.setProfundidade(resultadoDLS.getProfundidade());
                metricas.setCusto(resultadoDLS.getCusto());
                metricas.setCaminhoEncontrado(resultadoDLS.getCaminhoEncontrado());
                break;
            }
        }

        metricas.setTempoMs(System.currentTimeMillis() - inicio);
        return metricas;
    }

    // DLS - Busca em Profundidade Limitada (auxiliar do IDDFS)
    private static MetricasBusca dls(Node no, String codigoAlvo, Integer custoAlvo,
                                     int limite, MetricasBusca metricas) {
        MetricasBusca resultado = new MetricasBusca();
        metricas.incrementarNosExpandidos();

        // Verifica objetivo
        if (no.getDepth() == PROFUNDIDADE_ALVO) {
            if (codigoAlvo != null && custoAlvo != null) {
                if (no.getPathString().equals(codigoAlvo) && no.getCost() == custoAlvo) {
                    resultado.setSucesso(true);
                    resultado.setProfundidade(no.getDepth());
                    resultado.setCusto(no.getCost());
                    resultado.setCaminhoEncontrado(no.getPathString());
                    return resultado;
                }
            } else {
                resultado.setSucesso(true);
                resultado.setProfundidade(no.getDepth());
                resultado.setCusto(no.getCost());
                resultado.setCaminhoEncontrado(no.getPathString());
                return resultado;
            }
        }

        // Expande se não atingiu o limite
        if (no.getDepth() < limite) {
            for (int k : ORDEM_FILHOS) {
                Node filho = no.gerarFilho(k);
                metricas.incrementarNosGerados();
                MetricasBusca resultadoFilho = dls(filho, codigoAlvo, custoAlvo, limite, metricas);
                if (resultadoFilho.isSucesso()) {
                    return resultadoFilho;
                }
            }
        }

        return resultado;
    }

    // UCS - Busca de Custo Uniforme
    public static MetricasBusca ucs(String codigoAlvo, Integer custoAlvo) {
        MetricasBusca metricas = new MetricasBusca();
        long inicio = System.currentTimeMillis();

        PriorityQueue<Node> filaPrioridade = new PriorityQueue<>(
                Comparator.comparingInt(Node::getCost)
                        .thenComparing(n -> n.getPathString())
        );

        Node raiz = new Node();
        filaPrioridade.add(raiz);
        metricas.incrementarNosGerados();

        while (!filaPrioridade.isEmpty()) {
            Node atual = filaPrioridade.poll();
            metricas.incrementarNosExpandidos();

            // Verifica se chegou na profundidade alvo
            if (atual.getDepth() == PROFUNDIDADE_ALVO) {
                if (codigoAlvo != null && custoAlvo != null) {
                    // Objetivo A
                    if (atual.getPathString().equals(codigoAlvo) && atual.getCost() == custoAlvo) {
                        metricas.setSucesso(true);
                        metricas.setProfundidade(atual.getDepth());
                        metricas.setCusto(atual.getCost());
                        metricas.setCaminhoEncontrado(atual.getPathString());
                        break;
                    }
                } else {
                    // Objetivo B: UCS garante o menor custo
                    metricas.setSucesso(true);
                    metricas.setProfundidade(atual.getDepth());
                    metricas.setCusto(atual.getCost());
                    metricas.setCaminhoEncontrado(atual.getPathString());
                    break;
                }
            }

            // Expande filhos
            if (atual.getDepth() < PROFUNDIDADE_ALVO) {
                for (int k : ORDEM_FILHOS) {
                    Node filho = atual.gerarFilho(k);
                    filaPrioridade.add(filho);
                    metricas.incrementarNosGerados();
                }
            }
        }

        metricas.setTempoMs(System.currentTimeMillis() - inicio);
        return metricas;
    }
}