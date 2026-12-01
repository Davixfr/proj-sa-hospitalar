package com.hospitalar.view;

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
            System.out.println("3. Buscar Internação");
            System.out.println("4. Atualizar Internação");
            System.out.println("5. Excluir Internação");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> buscarInternacao();
                    case 4 -> atualizar();
                    case 5 -> excluir();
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


        System.out.println("\n--- Cadastrar Internacao ---");
        List<Paciente> paciente = new PacienteController().listarPacientes();
        paciente.forEach(System.out::println);
        System.out.print("ID Paciente: ");
        int idPaciente = Integer.parseInt(scanner.nextLine());

        List<Medico> medico = new MedicoController().listarMedicos();
        medico.forEach(System.out::println);
        System.out.print("ID Medico: ");
        int idMedico = Integer.parseInt(scanner.nextLine());

        List<Leito> leito = new LeitoController().listarLeitos();
        leito.forEach(System.out::println);
        System.out.print("ID Leito: ");
        int idLeito = Integer.parseInt(scanner.nextLine());

        if (leitoController.buscarLeito(idLeito).isOcupado()) {
            System.out.println("Leito já ocupado");
            return;
        }

        leitoController.ocuparLeito(idLeito, true);

        internacaoController.cadastrarInternacao(idPaciente, idMedico, idLeito);
        System.out.println("Internação cadastrado com sucesso!");
    }

    public void listar() throws Exception{

        System.out.println("\n--- Lista de Internações ---");
        List<Internacao> internacoes = internacaoController.listaInternacoes();

        if (internacoes.isEmpty()) {
            System.out.println("Nenhuma internação cadastrada.");
        } else {
            internacoes.forEach(System.out::println);
        }
    }

    public void buscarInternacao() throws Exception{
        System.out.println("\n--- Busca de Internação ---");
        System.out.print("Informe o ID da Internação a buscar: ");
        int id = Integer.parseInt(scanner.nextLine());

        Internacao internacao = internacaoController.buscarInternacao(id);

        if (internacao == null) {
            System.out.println("Internação não encontrado com o ID informado.");
            return;
        }

        System.out.println(internacao);
    }

    public void atualizar() throws Exception{

        System.out.println("\n--- Atualizar Internação ---");
        System.out.print("Informe o ID da Internação a atualizar: ");
        int id = Integer.parseInt(scanner.nextLine());

        Internacao internacaoExistente = internacaoController.buscarInternacao(id);
        if (internacaoExistente == null) {
            System.out.println("Internação não encontrada com o ID informado.");
            return;
        }

        System.out.print("Novo ID do paciente (" + internacaoExistente.getId_paciente() + "): ");
        String entradaPaciente = scanner.nextLine();
        int idPaciente;
        if (entradaPaciente.isBlank()) {
            idPaciente = internacaoExistente.getId_paciente();
        } else {
            idPaciente = Integer.parseInt(entradaPaciente);
            
            Paciente novoPaciente = pacienteController.buscarPaciente(idPaciente);
            if (novoPaciente == null) {
                System.out.println("Paciente não encontrado com o ID informado.");
                return;
            }
        }

        System.out.print("Novo ID do medico (" + internacaoExistente.getId_medico() + "): ");
        String entradaMedico = scanner.nextLine();
        int idMedico;
        if (entradaMedico.isBlank()) {
            idMedico = internacaoExistente.getId_medico();
        } else {
            idMedico = Integer.parseInt(entradaMedico);

            Medico novoMedico = medicoController.buscarMedico(idMedico);
            if (novoMedico == null) {
                System.out.println("Médico não encontrado com o ID informado.");
                return;
            }
        }

        System.out.print("Novo ID do leito (" + internacaoExistente.getId_leito() + "): ");
        String entradaLeito = scanner.nextLine();
        int idLeito;
        if (entradaLeito.isBlank()) {
            idLeito = internacaoExistente.getId_leito();
        } else {
            leitoController.ocuparLeito(internacaoExistente.getId_leito(), false);
            idLeito = Integer.parseInt(entradaLeito);

            Leito novoLeito = leitoController.buscarLeito(idLeito);
            if (novoLeito == null) {
                System.out.println("Leito não encontrado com o ID informado.");
                return;
            }if (novoLeito.isOcupado()) {
                System.out.println("Leito já ocupado");
                return;
            }
        }

        leitoController.ocuparLeito(idLeito, true);

        boolean sucesso = internacaoController.atualizarInternacao(id, idPaciente, idMedico, idLeito);
        if (sucesso) {
            System.out.println("✓ Internação atualizada com sucesso!");
        } else {
            System.out.println("Erro ao atualizar a internação.");
        }
    }

    public void excluir() throws Exception{

        System.out.println("\n--- Excluir Internação ---");
        System.out.print("Informe o ID da Internação a excluir: ");
        int id = Integer.parseInt(scanner.nextLine());

        int idLeito = internacaoController.buscarInternacao(id).getId_leito();

        boolean sucesso = internacaoController.deletarInternacao(id);
        if (sucesso) {
            System.out.println("✓ Internação excluída com sucesso!");
            leitoController.ocuparLeito(idLeito, false);
        } else {
            System.out.println("Internação não encontrada ou erro ao excluir.");
        }	    

    }        
    
}
