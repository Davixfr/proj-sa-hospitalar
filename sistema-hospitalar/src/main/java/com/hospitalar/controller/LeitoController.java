package com.hospitalar.controller;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.hospitalar.model.Leito;
import com.hospitalar.model.LeitoDAO;

public class LeitoController {

    private final LeitoDAO leitoDAO;

    public LeitoController(){
        this.leitoDAO = new LeitoDAO();
    }

    public void cadastrarLeito(String numeroQuarto, String tipo) throws SQLException{
        if (leitoDAO.buscarPorNumero(numeroQuarto) != null) {
            throw new IllegalArgumentException("Já existe um leito com o número " + numeroQuarto + ".");
        }

        Leito l = new Leito(numeroQuarto, tipo);
        leitoDAO.salvar(l);
    }

    public List<Leito> listarLeitos() throws SQLException{
        return leitoDAO.listarTodos();
    }

    public List<Leito> listarLeitosDisponiveis() throws SQLException{
        return leitoDAO.listarDisponiveis();
    }

    public Leito buscarLeito(String numeroQuarto) throws SQLException{
        return leitoDAO.buscarPorNumero(numeroQuarto);
    }

    public Leito buscarLeitoPorId(int id) throws SQLException{
        return leitoDAO.buscarPorId(id);
    }

    public boolean atualizarLeito(String numeroAtual, String novoNumero, String tipo) throws SQLException{
        Leito existente = leitoDAO.buscarPorNumero(numeroAtual);
        if (existente == null) {
            throw new IllegalArgumentException("Leito não encontrado com o número informado.");
        }

        if (!novoNumero.equals(numeroAtual) && leitoDAO.buscarPorNumero(novoNumero) != null) {
            throw new IllegalArgumentException("Já existe um leito com o número " + novoNumero + ".");
        }

        Leito l = new Leito(existente.getId(), novoNumero, tipo);
        return leitoDAO.atualizarRegistro(l);
    }

    public boolean ocuparLeito(int idLeito, boolean ocupado) throws SQLException{
        Leito l = new Leito(idLeito, ocupado);

        return leitoDAO.atualizarRegistroOcupado(l);
    }

    public boolean deletarLeito(String numeroQuarto) throws SQLException{
        Leito existente = leitoDAO.buscarPorNumero(numeroQuarto);
        if (existente == null) {
            return false;
        }
        if (existente.isOcupado()) {
            throw new IllegalArgumentException("Não é possível excluir um leito ocupado.");
        }
        try {
            return leitoDAO.excluir(existente.getId());
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Não é possível excluir o leito pois ele possui internações registradas.");
        }
    }
}
