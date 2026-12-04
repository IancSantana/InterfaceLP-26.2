package br.ufpb.dcx.lp.guilda;

import java.util.Objects;

public class Aventureiro {

    private String id;
    private String nome;
    private String classeCombate;
    private int nivel;
    private double recompensaAcumulada;

    private int forca;
    private int agilidade;
    private int inteligencia;
    private String vantagens;
    private String desvantagens;
    private String fraquezas;
    private String notasMestre;

    public Aventureiro() {
        this("", "", "", 1, 0.0);
    }

    public Aventureiro(String id, String nome, String classeCombate, int nivel, double recompensaAcumulada) {
        this(id, nome, classeCombate, nivel, recompensaAcumulada, 10, 10, 10, "Nenhuma", "Nenhuma", "Nenhuma", "");
    }

    public Aventureiro(String id, String nome, String classeCombate, int nivel, double recompensaAcumulada,
                       int forca, int agilidade, int inteligencia,
                       String vantagens, String desvantagens, String fraquezas, String notasMestre) {
        this.id = id;
        this.nome = nome;
        this.classeCombate = classeCombate;
        this.nivel = nivel;
        this.recompensaAcumulada = recompensaAcumulada;
        this.forca = forca;
        this.agilidade = agilidade;
        this.inteligencia = inteligencia;
        this.vantagens = vantagens;
        this.desvantagens = desvantagens;
        this.fraquezas = fraquezas;
        this.notasMestre = notasMestre;
    }

    public double calcularIndicePoder() {
        double baseAtributos = (forca * 1.4) + (agilidade * 1.3) + (inteligencia * 1.3);
        double bonusNivel = nivel * 8.5;
        int qtdVantagens = contarItens(vantagens);
        int qtdPenalidades = contarItens(desvantagens) + contarItens(fraquezas);
        double fatorTatico = (qtdVantagens * 4.5) - (qtdPenalidades * 3.5);
        return Math.max(1.0, baseAtributos + bonusNivel + fatorTatico);
    }

    private int contarItens(String texto) {
        if (texto == null || texto.trim().isEmpty() || texto.equalsIgnoreCase("Nenhuma") || texto.equals("-")) {
            return 0;
        }
        return texto.split(",").length;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getClasseCombate() {
        return classeCombate;
    }

    public void setClasseCombate(String classeCombate) {
        this.classeCombate = classeCombate;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public double getRecompensaAcumulada() {
        return recompensaAcumulada;
    }

    public void setRecompensaAcumulada(double recompensaAcumulada) {
        this.recompensaAcumulada = recompensaAcumulada;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public int getAgilidade() {
        return agilidade;
    }

    public void setAgilidade(int agilidade) {
        this.agilidade = agilidade;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public String getVantagens() {
        return vantagens;
    }

    public void setVantagens(String vantagens) {
        this.vantagens = vantagens;
    }

    public String getDesvantagens() {
        return desvantagens;
    }

    public void setDesvantagens(String desvantagens) {
        this.desvantagens = desvantagens;
    }

    public String getFraquezas() {
        return fraquezas;
    }

    public void setFraquezas(String fraquezas) {
        this.fraquezas = fraquezas;
    }

    public String getNotasMestre() {
        return notasMestre;
    }

    public void setNotasMestre(String notasMestre) {
        this.notasMestre = notasMestre;
    }

    @Override
    public String toString() {
        return "Aventureiro [" +
                "ID='" + id + '\'' +
                ", Nome='" + nome + '\'' +
                ", Classe='" + classeCombate + '\'' +
                ", Nível=" + nivel +
                ", Índice=" + String.format("%.1f", calcularIndicePoder()) +
                ']';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aventureiro that = (Aventureiro) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}