package com.hospitalar.controller;

import java.sql.SQLException;
import java.util.List;

import com.hospitalar.model.Leito;
import com.hospitalar.model.LeitoDAO;

public class LeitoController {

    private final LeitoDAO leitoDAO;

    public LeitoController(){
        this.leitoDAO = new LeitoDAO();
    }

    public void cadastrarLeito(String numeroQuarto, String tipo) throws SQLException{

        Leito l = new Leito(numeroQuarto, tipo);

        leitoDAO.salvar(l);
        
    }

    public List<Leito> listarLeitos() throws SQLException{
        return leitoDAO.listarTodos();
    }

    public Leito buscarLeito(int id) throws SQLException{
        return leitoDAO.buscarPorId(id);
    }

    public boolean atualizarLeito(int id, String numeroQuarto, String tipo) throws SQLException{
        Leito l = new Leito(id, numeroQuarto, tipo);

        return leitoDAO.atualizarRegistro(l);
    }

    public boolean ocuparLeito(int id, boolean ocupado) throws SQLException{
        Leito l = new Leito(id, ocupado);

        return leitoDAO.atualizarRegistroOcupado(l);
    }

    public boolean deletarLeito(int id) throws SQLException{
        return leitoDAO.excluir(id);
    }
}
