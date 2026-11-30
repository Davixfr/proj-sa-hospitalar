package com.hospitalar.controller;

import java.sql.SQLException;
import java.util.List;

import com.hospitalar.model.Medico;
import com.hospitalar.model.MedicoDAO;

public class MedicoController {

    private final MedicoDAO medicoDAO;

    public MedicoController(){
        this.medicoDAO = new MedicoDAO();
    }

    public void cadastrarMedico(String nome, String crm, String especialidade) throws SQLException{

        Medico m = new Medico(nome, crm, especialidade);

        medicoDAO.salvar(m);
        
    }

    public List<Medico> listarMedicos() throws SQLException{
        return medicoDAO.listarTodos();
    }

    public Medico buscarMedico(int id) throws SQLException{
        return medicoDAO.buscarPorId(id);
    }

    public boolean atualizarMedico(int id, String nome, String crm, String especialidade) throws SQLException{
        Medico m = new Medico(id, nome, crm, especialidade);

        return medicoDAO.atualizarRegistro(m);
    }

    public boolean deletarMedico(int id) throws SQLException{
        return medicoDAO.excluir(id);
    }
}
