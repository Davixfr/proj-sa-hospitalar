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

    public void cadastrarInternacao(String cpfPaciente, String crmMedico, String numeroLeito) throws SQLException{

        Paciente paciente = buscarPacienteObrigatorio(cpfPaciente);
        Medico medico = buscarMedicoObrigatorio(crmMedico);
        Leito leito = buscarLeitoLivre(numeroLeito);

        if (internacaoDAO.buscarAtivaPorPaciente(paciente.getId()) != null) {
            throw new IllegalArgumentException("Este paciente já possui uma internação ativa.");
        }

        Internacao i = new Internacao(paciente.getId(), medico.getId(), leito.getId(), LocalDate.now());
        internacaoDAO.salvar(i);
        leitoController.ocuparLeito(leito.getId(), true);
    }

    public List<Internacao> listaInternacoes() throws SQLException{
        return internacaoDAO.listarTodos();
    }

    public List<Internacao> buscarInternacoesDoPaciente(String cpfPaciente) throws SQLException{
        Paciente paciente = buscarPacienteObrigatorio(cpfPaciente);
        return internacaoDAO.listarPorPaciente(paciente.getId());
    }

    public Internacao buscarInternacaoAtiva(String cpfPaciente) throws SQLException{
        Paciente paciente = buscarPacienteObrigatorio(cpfPaciente);
        return internacaoDAO.buscarAtivaPorPaciente(paciente.getId());
    }

    public void atualizarInternacao(String cpfPaciente, String novoCpf, String novoCrm, String novoNumeroLeito) throws SQLException{
        Internacao atual = buscarInternacaoAtivaObrigatoria(cpfPaciente);

        int idPaciente = atual.getId_paciente();
        int idMedico = atual.getId_medico();
        int idLeitoAntigo = atual.getId_leito();
        int idLeitoNovo = idLeitoAntigo;

        if (!novoCpf.isBlank() && !novoCpf.equals(cpfPaciente)) {
            Paciente novoPaciente = buscarPacienteObrigatorio(novoCpf);
            if (internacaoDAO.buscarAtivaPorPaciente(novoPaciente.getId()) != null) {
                throw new IllegalArgumentException("O novo paciente já possui uma internação ativa.");
            }
            idPaciente = novoPaciente.getId();
        }

        if (!novoCrm.isBlank()) {
            idMedico = buscarMedicoObrigatorio(novoCrm).getId();
        }

        if (!novoNumeroLeito.isBlank()) {
            Leito leitoAntigo = leitoController.buscarLeitoPorId(idLeitoAntigo);
            boolean mesmoLeito = leitoAntigo != null && novoNumeroLeito.equals(leitoAntigo.getNumeroQuarto());
            if (!mesmoLeito) {
                idLeitoNovo = buscarLeitoLivre(novoNumeroLeito).getId();
            }
        }

        Internacao i = new Internacao(atual.getId(), idPaciente, idMedico, idLeitoNovo);
        boolean sucesso = internacaoDAO.atualizarRegistro(i);
        if (!sucesso) {
            throw new IllegalStateException("Erro ao atualizar a internação.");
        }

        if (idLeitoNovo != idLeitoAntigo) {
            leitoController.ocuparLeito(idLeitoAntigo, false);
            leitoController.ocuparLeito(idLeitoNovo, true);
        }
    }

    public void registrarAlta(String cpfPaciente, LocalDate dataAlta) throws SQLException{
        Internacao internacao = buscarInternacaoAtivaObrigatoria(cpfPaciente);

        if (dataAlta == null) {
            dataAlta = LocalDate.now();
        }
        if (dataAlta.isBefore(internacao.getDataEntrada())) {
            throw new IllegalArgumentException("A data de alta não pode ser anterior à data de entrada.");
        }

        boolean sucesso = internacaoDAO.atualizarRegistroAlta(new Internacao(internacao.getId(), dataAlta));
        if (!sucesso) {
            throw new IllegalStateException("Erro ao registrar a alta.");
        }

        leitoController.ocuparLeito(internacao.getId_leito(), false);
    }

    public void deletarInternacao(String cpfPaciente) throws SQLException{
        Internacao internacao = buscarInternacaoAtivaObrigatoria(cpfPaciente);

        boolean sucesso = internacaoDAO.excluir(internacao.getId());
        if (!sucesso) {
            throw new IllegalStateException("Erro ao excluir a internação.");
        }

        leitoController.ocuparLeito(internacao.getId_leito(), false);
    }


    private Paciente buscarPacienteObrigatorio(String cpf) throws SQLException {
        Paciente paciente = pacienteController.buscarPaciente(cpf);
        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não encontrado com o CPF " + cpf + ".");
        }
        return paciente;
    }

    private Medico buscarMedicoObrigatorio(String crm) throws SQLException {
        Medico medico = medicoController.buscarMedico(crm);
        if (medico == null) {
            throw new IllegalArgumentException("Médico não encontrado com o CRM " + crm + ".");
        }
        return medico;
    }

    private Leito buscarLeitoLivre(String numero) throws SQLException {
        Leito leito = leitoController.buscarLeito(numero);
        if (leito == null) {
            throw new IllegalArgumentException("Leito não encontrado com o número " + numero + ".");
        }
        if (leito.isOcupado()) {
            throw new IllegalArgumentException("O leito " + numero + " já está ocupado.");
        }
        return leito;
    }

    private Internacao buscarInternacaoAtivaObrigatoria(String cpfPaciente) throws SQLException {
        Internacao internacao = buscarInternacaoAtiva(cpfPaciente);
        if (internacao == null) {
            throw new IllegalArgumentException("Nenhuma internação ativa para o CPF " + cpfPaciente + ".");
        }
        return internacao;
    }
}
