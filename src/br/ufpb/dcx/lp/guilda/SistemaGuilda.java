package br.ufpb.dcx.lp.guilda;

import java.util.List;

public interface SistemaGuilda {

    void cadastrarAventureiro(Aventureiro aventureiro) throws AventureiroJaExisteException;

    Aventureiro buscarAventureiroPorId(String id) throws AventureiroInexistenteException;

    List<Aventureiro> pesquisarPorClasse(String classeCombate);

    List<Aventureiro> listarTodosAventureiros();

    void removerAventureiro(String id) throws AventureiroInexistenteException;

    double calcularMediaPoderGuilda();

    Aventureiro obterMaisForte();

    Aventureiro obterMaisFraco();
}