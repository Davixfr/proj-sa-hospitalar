package com.hospitalar.controller;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.util.List;

import com.hospitalar.model.Paciente;
import com.hospitalar.model.PacienteDAO;

public class PacienteController {

    private final PacienteDAO pacienteDAO;

    public PacienteController(){
        this.pacienteDAO = new PacienteDAO();
    }

    public void cadastrarPaciente(String nome, String cpf, LocalDate dataNascimento) throws SQLException{
        if (pacienteDAO.buscarPorCPF(cpf) != null) {
            throw new IllegalArgumentException("Já existe um paciente com o CPF " + cpf + ".");
        }

        Paciente p = new Paciente(nome, cpf, dataNascimento);
        pacienteDAO.salvar(p);
    }

    public List<Paciente> listarPacientes() throws SQLException{
        return pacienteDAO.listarTodos();
    }

    public Paciente buscarPaciente(String cpf) throws SQLException{
        return pacienteDAO.buscarPorCPF(cpf);
    }

    public Paciente buscarPacientePorId(int id) throws SQLException{
        return pacienteDAO.buscarPorId(id);
    }

    public boolean atualizarPaciente(int id, String nome, String cpf, LocalDate dataNascimento) throws SQLException{
        Paciente p = new Paciente(id, nome, cpf, dataNascimento);

        return pacienteDAO.atualizarRegistro(p);
    }

    public boolean deletarPaciente(String cpf) throws SQLException{
        try {
            return pacienteDAO.excluir(cpf);
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException("Não é possível excluir o paciente pois ele possui internações registradas.");
        }
    }
}
