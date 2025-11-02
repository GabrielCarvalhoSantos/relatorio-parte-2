public class Main {

    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("PARTE II: ÁRVORE 5-ÁRIA COM BUSCA CEGA");
        System.out.println("=".repeat(80));

        // Respostas teóricas
        imprimirRespostasTeoricas();

        System.out.println("\n" + "=".repeat(80));
        System.out.println("TESTES PRÁTICOS - OBJETIVO A");
        System.out.println("=".repeat(80));

        // Objetivo A: código fixo "1234012340" com custo = 17
        String codigoA = "1234012340";
        int custoA = 17;

        System.out.println("\nObjetivo A: Encontrar código '" + codigoA + "' com custo = " + custoA);
        System.out.println("-".repeat(80));

        System.out.println("\n[BFS - Busca em Largura]");
        MetricasBusca bfsA = AlgoritmosBusca.bfs(codigoA, custoA);
        System.out.println(bfsA);

        System.out.println("\n[DFS - Busca em Profundidade]");
        MetricasBusca dfsA = AlgoritmosBusca.dfs(codigoA, custoA, false);
        System.out.println(dfsA);

        System.out.println("\n[IDDFS - Busca em Profundidade Iterativa]");
        MetricasBusca iddfsA = AlgoritmosBusca.iddfs(codigoA, custoA);
        System.out.println(iddfsA);

        System.out.println("\n[UCS - Busca de Custo Uniforme]");
        MetricasBusca ucsA = AlgoritmosBusca.ucs(codigoA, custoA);
        System.out.println(ucsA);

        // Tabela resumo Objetivo A
        System.out.println("\n" + "-".repeat(80));
        System.out.println("TABELA RESUMO - OBJETIVO A");
        System.out.println("-".repeat(80));
        imprimirTabelaResumo("Objetivo A", bfsA, dfsA, iddfsA, ucsA);

        // Objetivo B: caminho mais barato
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TESTES PRÁTICOS - OBJETIVO B");
        System.out.println("=".repeat(80));
        System.out.println("\nObjetivo B: Encontrar caminho de menor custo (profundidade 10)");
        System.out.println("-".repeat(80));

        System.out.println("\n[BFS - Busca em Largura]");
        MetricasBusca bfsB = AlgoritmosBusca.bfs(null, null);
        System.out.println(bfsB);

        System.out.println("\n[DFS - Busca em Profundidade (ordem 0,1,2,3,4)]");
        MetricasBusca dfsB = AlgoritmosBusca.dfs(null, null, false);
        System.out.println(dfsB);

        System.out.println("\n[DFS - Busca em Profundidade (ordem 4,3,2,1,0)]");
        MetricasBusca dfsBInverso = AlgoritmosBusca.dfs(null, null, true);
        System.out.println(dfsBInverso);

        System.out.println("\n[IDDFS - Busca em Profundidade Iterativa]");
        MetricasBusca iddfsB = AlgoritmosBusca.iddfs(null, null);
        System.out.println(iddfsB);

        System.out.println("\n[UCS - Busca de Custo Uniforme]");
        MetricasBusca ucsB = AlgoritmosBusca.ucs(null, null);
        System.out.println(ucsB);

        // Tabela resumo Objetivo B
        System.out.println("\n" + "-".repeat(80));
        System.out.println("TABELA RESUMO - OBJETIVO B");
        System.out.println("-".repeat(80));
        imprimirTabelaResumo("Objetivo B", bfsB, dfsB, iddfsB, ucsB);

        System.out.println("\n" + "=".repeat(80));
        System.out.println("FIM DA EXECUÇÃO");
        System.out.println("=".repeat(80));
    }

    private static void imprimirRespostasTeoricas() {
        System.out.println("\n(a) CONTAGEM RÁPIDA");
        System.out.println("-".repeat(80));
        long nosNivel10 = (long) Math.pow(5, 10);
        System.out.println("Nós no nível 10: " + nosNivel10 + " = 5^10");

        long totalNos = 0;
        for (int i = 0; i <= 10; i++) {
            totalNos += Math.pow(5, i);
        }
        System.out.println("Total de nós (nível 0 ao 10): " + totalNos);
        System.out.println("Fórmula: soma de 5^i para i=0 até 10 = (5^11 - 1) / (5 - 1)");

        System.out.println("\n(b) FAIXA DE CUSTOS");
        System.out.println("-".repeat(80));
        System.out.println("Menor custo: 0 (todos os k_d = 0, caminho: 0000000000)");
        System.out.println("Maior custo: 40 (todos os k_d = 4, caminho: 4444444444)");
        System.out.println("Justificativa: O custo é a soma dos rótulos. Mínimo = 10×0 = 0, Máximo = 10×4 = 40");

        System.out.println("\n(c) OBJETIVO A - Código fixo com custo = 17");
        System.out.println("-".repeat(80));
        System.out.println("i. Qual algoritmo encontra primeiro?");
        System.out.println("   IDDFS tende a encontrar primeiro, pois explora sistematicamente por");
        System.out.println("   profundidade até o nível alvo. DFS pode ser mais rápido dependendo da");
        System.out.println("   posição do código na árvore. BFS deve expandir todos os níveis anteriores.");

        System.out.println("\nii. Algum método é ótimo em custo?");
        System.out.println("   Não. Para objetivo A, queremos um código ESPECÍFICO com custo específico.");
        System.out.println("   Nenhum algoritmo busca otimizar custo aqui, apenas encontrar o alvo exato.");

        System.out.println("\n(d) OBJETIVO B - Caminho de menor custo");
        System.out.println("-".repeat(80));
        System.out.println("i. BFS garante menor custo?");
        System.out.println("   NÃO. BFS expande por profundidade/nível, não por custo. Pode encontrar");
        System.out.println("   um caminho mais caro antes de um mais barato no mesmo nível.");

        System.out.println("\nii. UCS garante menor custo?");
        System.out.println("   SIM. UCS expande nós por ordem de custo acumulado. A condição necessária");
        System.out.println("   é que os custos sejam não-negativos (c(d,k) >= 0), o que é satisfeito");
        System.out.println("   aqui pois k ∈ {0,1,2,3,4}, todos >= 0.");

        System.out.println("\niii. DFS pode encontrar caminho mais caro primeiro?");
        System.out.println("   SIM. DFS explora um ramo completo antes de outros. Com ordem 0,1,2,3,4,");
        System.out.println("   ela vai primeiro pelo caminho 0000000000 (custo 0). Mas se buscarmos");
        System.out.println("   outro código, pode achar um caro antes. A ordem dos filhos determina");
        System.out.println("   qual ramo é explorado primeiro.");

        System.out.println("\n(e) ORDEM DOS FILHOS NA DFS");
        System.out.println("-".repeat(80));
        System.out.println("Ordem 0,1,2,3,4: DFS tende a achar caminhos MAIS BARATOS primeiro,");
        System.out.println("pois explora primeiro os filhos com menor rótulo (menor custo).");
        System.out.println("\nOrdem 4,3,2,1,0: DFS tende a achar caminhos MAIS CAROS primeiro,");
        System.out.println("pois explora primeiro os filhos com maior rótulo (maior custo).");

        System.out.println("\n(f) COMPLEXIDADE");
        System.out.println("-".repeat(80));
        System.out.println("Memória (BFS vs DFS): BFS gasta MUITO MAIS memória, pois mantém todos os");
        System.out.println("nós de um nível na fila. DFS mantém apenas o caminho atual na pilha.");
        System.out.println("\nReexploração (IDDFS vs BFS): IDDFS reexplora MAIS nós rasos, pois refaz a");
        System.out.println("busca incrementando o limite. BFS expande cada nó apenas uma vez.");
    }

    private static void imprimirTabelaResumo(String objetivo, MetricasBusca bfs,
                                             MetricasBusca dfs, MetricasBusca iddfs,
                                             MetricasBusca ucs) {
        System.out.printf("%-10s | %12s | %12s | %10s | %10s | %8s | %8s%n",
                "Algoritmo", "Nós Gerados", "Nós Expand.", "Tempo(ms)",
                "Profund.", "Custo", "Sucesso");
        System.out.println("-".repeat(80));

        System.out.printf("%-10s | %12d | %12d | %10d | %10d | %8d | %8s%n",
                "BFS", bfs.getNosGerados(), bfs.getNosExpandidos(),
                bfs.getTempoMs(), bfs.getProfundidade(), bfs.getCusto(),
                bfs.isSucesso() ? "SIM" : "NÃO");

        System.out.printf("%-10s | %12d | %12d | %10d | %10d | %8d | %8s%n",
                "DFS", dfs.getNosGerados(), dfs.getNosExpandidos(),
                dfs.getTempoMs(), dfs.getProfundidade(), dfs.getCusto(),
                dfs.isSucesso() ? "SIM" : "NÃO");

        System.out.printf("%-10s | %12d | %12d | %10d | %10d | %8d | %8s%n",
                "IDDFS", iddfs.getNosGerados(), iddfs.getNosExpandidos(),
                iddfs.getTempoMs(), iddfs.getProfundidade(), iddfs.getCusto(),
                iddfs.isSucesso() ? "SIM" : "NÃO");

        System.out.printf("%-10s | %12d | %12d | %10d | %10d | %8d | %8s%n",
                "UCS", ucs.getNosGerados(), ucs.getNosExpandidos(),
                ucs.getTempoMs(), ucs.getProfundidade(), ucs.getCusto(),
                ucs.isSucesso() ? "SIM" : "NÃO");
    }
}


