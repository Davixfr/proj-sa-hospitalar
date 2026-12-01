package com.hospitalar.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import com.hospitalar.model.Internacao;
import com.hospitalar.model.InternacaoDAO;
import com.hospitalar.model.Leito;
import com.hospitalar.model.Medico;
import com.hospitalar.model.Paciente;

public class InternacaoController {

    private final InternacaoDAO internacaoDAO;
    private final PacienteController pacienteController;
    private final MedicoController medicoController;
    private final LeitoController leitoController;

    public InternacaoController(){
        this.internacaoDAO = new InternacaoDAO();
        this.pacienteController = new PacienteController();
        this.medicoController = new MedicoController();
        this.leitoController = new LeitoController();
    }

    public void cadastrarInternacao(int idPaciente, int idMedico, int idLeito) throws SQLException{

        Paciente paciente = pacienteController.buscarPaciente(idPaciente);
        Medico medico = medicoController.buscarMedico(idMedico);
        Leito leito = leitoController.buscarLeito(idLeito);

        if (paciente == null) {
            System.out.println("Paciente não encontrado com o ID informado.");
            return;
        }else if (medico == null) {
            System.out.println("Médico não encontrado com o ID informado.");
            return;
        }else if (leito == null) {
            System.out.println("Leito não encontrado com o ID informado.");
            return;
        }


        Internacao i = new Internacao(idPaciente, idMedico, idLeito, LocalDate.now());
        internacaoDAO.salvar(i);
        
    }

    public List<Internacao> listaInternacoes() throws SQLException{
        return internacaoDAO.listarTodos();
    }

    public Internacao buscarInternacao(int id) throws SQLException{
        return internacaoDAO.buscarPorId(id);
    }

    public boolean atualizarInternacao(int id, int idPaciente, int idMedico, int idLeito) throws SQLException{
        Internacao i = new Internacao(id, idPaciente, idMedico, idLeito);

        return internacaoDAO.atualizarRegistro(i);
    }

    public boolean deletarInternacao(int id) throws SQLException{
        return internacaoDAO.excluir(id);
    }
}
