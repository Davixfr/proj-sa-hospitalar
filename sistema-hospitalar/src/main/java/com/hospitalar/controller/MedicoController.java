package com.hospitalar.controller;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import com.hospitalar.model.Medico;
import com.hospitalar.model.MedicoDAO;

public class MedicoController {

    private final MedicoDAO medicoDAO;

    public MedicoController(){
        this.medicoDAO = new MedicoDAO();
    }

    public void cadastrarMedico(String nome, String crm, String especialidade) throws SQLException{
        if (medicoDAO.buscarPorCrm(crm) != null) {
            throw new IllegalArgumentException("Já existe um médico com o CRM " + crm + ".");
        }

        Medico m = new Medico(nome, crm, especialidade);
        medicoDAO.salvar(m);
    }

    public List<Medico> listarMedicos() throws SQLException{
        return medicoDAO.listarTodos();
    }

    public Medico buscarMedico(String crm) throws SQLException{
        return medicoDAO.buscarPorCrm(crm);
    }

    public Medico buscarMedicoPorId(int id) throws SQLException{
        return medicoDAO.buscarPorId(id);
    }

    public boolean atualizarMedico(int id, String nome, String crm, String especialidade) throws SQLException{
        Medico m = new Medico(id, nome, crm, especialidade);

        return medicoDAO.atualizarRegistro(m);
    }

    public boolean deletarMedico(String crm) throws SQLException{
        try {
            return medicoDAO.excluir(crm);
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Não é possível excluir o médico pois ele possui internações registradas.");
        }
    }
}
