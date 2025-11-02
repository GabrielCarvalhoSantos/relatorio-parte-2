public class MetricasBusca {
    private int nosGerados;
    private int nosExpandidos;
    private long tempoMs;
    private int profundidade;
    private int custo;
    private boolean sucesso;
    private String caminhoEncontrado;

    public MetricasBusca() {
        this.nosGerados = 0;
        this.nosExpandidos = 0;
        this.tempoMs = 0;
        this.profundidade = 0;
        this.custo = 0;
        this.sucesso = false;
        this.caminhoEncontrado = "";
    }

    public void incrementarNosGerados() {
        nosGerados++;
    }

    public void incrementarNosExpandidos() {
        nosExpandidos++;
    }

    // Getters e Setters
    public int getNosGerados() { return nosGerados; }
    public void setNosGerados(int n) { nosGerados = n; }

    public int getNosExpandidos() { return nosExpandidos; }
    public void setNosExpandidos(int n) { nosExpandidos = n; }

    public long getTempoMs() { return tempoMs; }
    public void setTempoMs(long t) { tempoMs = t; }

    public int getProfundidade() { return profundidade; }
    public void setProfundidade(int p) { profundidade = p; }

    public int getCusto() { return custo; }
    public void setCusto(int c) { custo = c; }

    public boolean isSucesso() { return sucesso; }
    public void setSucesso(boolean s) { sucesso = s; }

    public String getCaminhoEncontrado() { return caminhoEncontrado; }
    public void setCaminhoEncontrado(String c) { caminhoEncontrado = c; }

    @Override
    public String toString() {
        return String.format("Nós Gerados: %d | Nós Expandidos: %d | Tempo: %d ms | " +
                        "Profundidade: %d | Custo: %d | Sucesso: %s | Caminho: %s",
                nosGerados, nosExpandidos, tempoMs, profundidade,
                custo, sucesso, caminhoEncontrado);
    }
}

