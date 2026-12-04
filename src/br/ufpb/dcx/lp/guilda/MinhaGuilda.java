package br.ufpb.dcx.lp.guilda;

import java.util.ArrayList;
import java.util.List;

public class MinhaGuilda implements SistemaGuilda {

    private List<Aventureiro> aventureiros;

    public MinhaGuilda() {
        this.aventureiros = new ArrayList<>();
    }

    @Override
    public void cadastrarAventureiro(Aventureiro aventureiro) throws AventureiroJaExisteException {
        if (this.aventureiros.contains(aventureiro)) {
            throw new AventureiroJaExisteException("Já existe um aventureiro com o ID: " + aventureiro.getId());
        }
        this.aventureiros.add(aventureiro);
    }

    @Override
    public Aventureiro buscarAventureiroPorId(String id) throws AventureiroInexistenteException {
        for (Aventureiro a : this.aventureiros) {
            if (a.getId().equalsIgnoreCase(id)) {
                return a;
            }
        }
        throw new AventureiroInexistenteException("Aventureiro não encontrado com o ID: " + id);
    }

    @Override
    public List<Aventureiro> pesquisarPorClasse(String classeCombate) {
        List<Aventureiro> resultado = new ArrayList<>();
        for (Aventureiro a : this.aventureiros) {
            if (a.getClasseCombate().equalsIgnoreCase(classeCombate)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    @Override
    public List<Aventureiro> listarTodosAventureiros() {
        return new ArrayList<>(this.aventureiros);
    }

    @Override
    public void removerAventureiro(String id) throws AventureiroInexistenteException {
        Aventureiro encontrado = buscarAventureiroPorId(id);
        this.aventureiros.remove(encontrado);
    }

    @Override
    public double calcularMediaPoderGuilda() {
        if (this.aventureiros.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (Aventureiro a : this.aventureiros) {
            soma += a.calcularIndicePoder();
        }
        return soma / this.aventureiros.size();
    }

    @Override
    public Aventureiro obterMaisForte() {
        if (this.aventureiros.isEmpty()) {
            return null;
        }
        Aventureiro topo = this.aventureiros.get(0);
        for (Aventureiro a : this.aventureiros) {
            if (a.calcularIndicePoder() > topo.calcularIndicePoder()) {
                topo = a;
            }
        }
        return topo;
    }

    @Override
    public Aventureiro obterMaisFraco() {
        if (this.aventureiros.isEmpty()) {
            return null;
        }
        Aventureiro base = this.aventureiros.get(0);
        for (Aventureiro a : this.aventureiros) {
            if (a.calcularIndicePoder() < base.calcularIndicePoder()) {
                base = a;
            }
        }
        return base;
    }
}