package com.hospitalar.controller;

import java.rmi.server.RemoteStub;
import java.sql.SQLException;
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

        Paciente p = new Paciente(nome, cpf, dataNascimento);

        pacienteDAO.salvar(p);
        
    }

    public List<Paciente> listarPacientes() throws SQLException{
        return pacienteDAO.listarTodos();
    }

    public Paciente buscarPaciente(int id) throws SQLException{
        return pacienteDAO.buscarPorId(id);
    }

    public boolean atualizarPaciente(int id, String nome, String cpf, LocalDate dataNascimento) throws SQLException{
        Paciente p = new Paciente(id, nome, cpf, dataNascimento);

        return pacienteDAO.atualizarRegistro(p);
    }

    public boolean deletarPaciente(int id) throws SQLException{
        return pacienteDAO.excluir(id);
    }
}
