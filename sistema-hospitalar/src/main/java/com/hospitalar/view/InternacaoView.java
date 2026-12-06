package com.hospitalar.view;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.hospitalar.controller.InternacaoController;
import com.hospitalar.controller.LeitoController;
import com.hospitalar.controller.MedicoController;
import com.hospitalar.controller.PacienteController;
import com.hospitalar.model.Internacao;
import com.hospitalar.model.Leito;
import com.hospitalar.model.Medico;
import com.hospitalar.model.Paciente;

public class InternacaoView {

    private final InternacaoController internacaoController;
    private final LeitoController leitoController;
    private final MedicoController medicoController;
    private final PacienteController pacienteController;
    private final Scanner scanner;

    public InternacaoView() {
        internacaoController = new InternacaoController();
        leitoController = new LeitoController();
        medicoController = new MedicoController();
        pacienteController = new PacienteController();
        scanner = new Scanner(System.in);
    }

    public void exibirMenu(){
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE INTERNAÇÕES ==========");
            System.out.println("1. Cadastrar Internação");
            System.out.println("2. Listar Internações");
            System.out.println("3. Buscar Internações do Paciente");
            System.out.println("4. Registrar alta de Internação");
            System.out.println("5. Atualizar Internação");
            System.out.println("6. Excluir Internação");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> buscarInternacao();
                    case 4 -> registrarAlta();
                    case 5 -> atualizar();
                    case 6 -> excluir();
                    case 0 -> System.out.println("Saindo do sistema...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números válidos.");
            } catch (Exception e) {
                System.out.println("Erro na operação: " + e.getMessage());
            }
        }
    }

    public void cadastrar() throws Exception {

        System.out.println("\n--- Cadastrar Internação ---");
        pacienteController.listarPacientes()
            .forEach(p -> System.out.println(p.getCpfMascarado() + " - " + p.getNome()));
        System.out.print("CPF do Paciente: ");
        String cpfPaciente = scanner.nextLine().trim();

        medicoController.listarMedicos()
            .forEach(m -> System.out.println(m.getCrm() + " - " + m.getNome() + " - " + m.getEspecialidade()));
        System.out.print("CRM do Médico: ");
        String crmMedico = scanner.nextLine().trim();

        leitoController.listarLeitos().stream()
            .filter(l -> !l.isOcupado())
            .forEach(l -> System.out.println(l.getNumeroQuarto() + " - " + l.getTipo()));
        System.out.print("Número do Leito: ");
        String numeroLeito = scanner.nextLine().trim();

        internacaoController.cadastrarInternacao(cpfPaciente, crmMedico, numeroLeito);
        System.out.println("✓ Internação cadastrada com sucesso!");
    }

    public void listar() throws Exception{

        System.out.println("\n--- Lista de Internações ---");
        List<Internacao> internacoes = internacaoController.listaInternacoes();

        if (internacoes.isEmpty()) {
            System.out.println("Nenhuma internação cadastrada.");
        } else {
            for (Internacao i : internacoes) {
                System.out.println(formatar(i));
            }
        }
    }

    public void buscarInternacao() throws Exception{
        System.out.println("\n--- Internações do Paciente ---");
        System.out.print("Informe o CPF do Paciente: ");
        String cpf = scanner.nextLine().trim();

        List<Internacao> internacoes = internacaoController.buscarInternacoesDoPaciente(cpf);

        if (internacoes.isEmpty()) {
            System.out.println("Nenhuma internação encontrada para este paciente.");
            return;
        }

        for (Internacao i : internacoes) {
            System.out.println(formatar(i));
        }
    }

    public void registrarAlta() throws Exception{
        System.out.println("\n--- Registrar alta de Internação ---");
        System.out.print("Informe o CPF do Paciente que receberá alta: ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Data de alta (dd/MM/yyyy) [Enter para hoje]: ");
        String entradaData = scanner.nextLine().trim();

        LocalDate dataAlta;
        if (entradaData.isBlank()) {
            dataAlta = LocalDate.now();
        } else {
            try {
                dataAlta = LocalDate.parse(entradaData, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data inválido. Use dd/MM/yyyy.");
                return;
            }
        }

        internacaoController.registrarAlta(cpf, dataAlta);
        System.out.println("✓ Alta registrada com sucesso! Leito liberado.");
    }

    public void atualizar() throws Exception{

        System.out.println("\n--- Atualizar Internação ---");
        System.out.print("Informe o CPF do Paciente com internação ativa: ");
        String cpf = scanner.nextLine().trim();

        Internacao internacao = internacaoController.buscarInternacaoAtiva(cpf);
        if (internacao == null) {
            System.out.println("Nenhuma internação ativa para o CPF informado.");
            return;
        }

        Medico medicoAtual = medicoController.buscarMedicoPorId(internacao.getId_medico());
        Leito leitoAtual = leitoController.buscarLeitoPorId(internacao.getId_leito());

        System.out.println("(Deixe em branco para manter o valor atual)");

        System.out.print("Novo CPF do paciente (" + cpf + "): ");
        String novoCpf = scanner.nextLine().trim();

        System.out.print("Novo CRM do médico (" + (medicoAtual != null ? medicoAtual.getCrm() : "-") + "): ");
        String novoCrm = scanner.nextLine().trim();

        System.out.print("Novo número do leito (" + (leitoAtual != null ? leitoAtual.getNumeroQuarto() : "-") + "): ");
        String novoLeito = scanner.nextLine().trim();

        internacaoController.atualizarInternacao(cpf, novoCpf, novoCrm, novoLeito);
        System.out.println("✓ Internação atualizada com sucesso!");
    }

    public void excluir() throws Exception{

        System.out.println("\n--- Excluir Internação ---");
        System.out.print("Informe o CPF do Paciente com internação ativa: ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Confirma a exclusão da internação ativa deste paciente? (s/n): ");
        if (!scanner.nextLine().trim().equalsIgnoreCase("s")) {
            System.out.println("Exclusão cancelada.");
            return;
        }

        internacaoController.deletarInternacao(cpf);
        System.out.println("✓ Internação excluída com sucesso! Leito liberado.");
    }

    private String formatar(Internacao i) throws SQLException {
        Paciente p = pacienteController.buscarPacientePorId(i.getId_paciente());
        Medico m = medicoController.buscarMedicoPorId(i.getId_medico());
        Leito l = leitoController.buscarLeitoPorId(i.getId_leito());

        String paciente = p != null ? p.getNome() + " (CPF " + p.getCpfMascarado() + ")" : "?";
        String medico = m != null ? m.getNome() + " (" + m.getCrm() + ")" : "?";
        String leito = l != null ? l.getNumeroQuarto() : "?";
        String alta = i.getDataAlta() != null ? i.getDataAlta().toString() : "em andamento";

        return "Paciente: " + paciente
            + " | Médico: " + medico
            + " | Leito: " + leito
            + " | Entrada: " + i.getDataEntrada()
            + " | Alta: " + alta;
    }

}
