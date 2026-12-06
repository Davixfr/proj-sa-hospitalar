package com.hospitalar.view;

import java.util.List;
import java.util.Scanner;

import com.hospitalar.controller.MedicoController;
import com.hospitalar.model.Medico;

public class MedicoView {

    private final MedicoController medicoController;
    private final Scanner scanner;

    public MedicoView() {
        medicoController = new MedicoController();
        scanner = new Scanner(System.in);
    }

    public void exibirMenu(){
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE MÉDICOS ==========");
            System.out.println("1. Cadastrar Médico");
            System.out.println("2. Listar Médicos");
            System.out.println("3. Buscar Médico");
            System.out.println("4. Atualizar Médico");
            System.out.println("5. Excluir Médico");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> buscarMedico();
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


        System.out.println("\n--- Cadastrar Médico ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CRM: ");
        String crm = scanner.nextLine().trim();

        System.out.print("ESPECIALIDADE: ");
        String especialidade = scanner.nextLine();

        medicoController.cadastrarMedico(nome, crm, especialidade);
        System.out.println("Médico cadastrado com sucesso!");
    }

    public void listar() throws Exception{

        System.out.println("\n--- Lista de Médicos ---");
        List<Medico> medicos = medicoController.listarMedicos();

        if (medicos.isEmpty()) {
            System.out.println("Nenhum médico cadastrado.");
        } else {
            medicos.forEach(System.out::println);
        }
    }

    public void buscarMedico() throws Exception{
        System.out.println("\n--- Busca de Médico ---");
        System.out.print("Informe o CRM do Médico a buscar: ");
        String crm = scanner.nextLine().trim();

        Medico medico = medicoController.buscarMedico(crm);

        if (medico == null) {
            System.out.println("Médico não encontrado com o CRM informado.");
            return;
        }

        System.out.println(medico);
    }

    public void atualizar() throws Exception{

        System.out.println("\n--- Atualizar Médico ---");
        System.out.print("Informe o CRM do médico a atualizar: ");
        String crmAtual = scanner.nextLine().trim();

        Medico medicoExistente = medicoController.buscarMedico(crmAtual);
        if (medicoExistente == null) {
            System.out.println("Médico não encontrado com o CRM informado.");
            return;
        }

        System.out.print("Novo nome (" + medicoExistente.getNome() + "): ");
        String nome = scanner.nextLine();
        if (nome.isBlank()) nome = medicoExistente.getNome();

        System.out.print("Novo CRM (" + medicoExistente.getCrm() + "): ");
        String crm = scanner.nextLine().trim();
        if (crm.isBlank()) crm = medicoExistente.getCrm();

        System.out.print("Nova ESPECIALIDADE (" + medicoExistente.getEspecialidade() + "): ");
        String especialidade = scanner.nextLine();
        if (especialidade.isBlank()) especialidade = medicoExistente.getEspecialidade();

        int id = medicoExistente.getId();
        boolean sucesso = medicoController.atualizarMedico(id, nome, crm, especialidade);
        if (sucesso) {
            System.out.println("✓ Médico atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar o médico.");
        }
    }

    public void excluir() throws Exception{

        System.out.println("\n--- Excluir Médico ---");
        System.out.print("Informe o CRM do Médico a excluir: ");
        String crm = scanner.nextLine().trim();

        boolean sucesso = medicoController.deletarMedico(crm);
        if (sucesso) {
            System.out.println("✓ Médico excluído com sucesso!");
        } else {
            System.out.println("Médico não encontrado ou erro ao excluir.");
        }	    

    }        
    
}
