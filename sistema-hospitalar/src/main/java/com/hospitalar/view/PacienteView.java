package com.hospitalar.view;

import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.hospitalar.controller.PacienteController;
import com.hospitalar.model.Paciente;

public class PacienteView {

    private final PacienteController pacienteController;
    private final Scanner scanner;

    public PacienteView() {
        pacienteController = new PacienteController();
        scanner = new Scanner(System.in);
    }

    public void exibirMenu(){
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE PACIENTES ==========");
            System.out.println("1. Cadastrar Paciente");
            System.out.println("2. Listar Pacientes");
            System.out.println("3. Buscar Paciente");
            System.out.println("4. Atualizar Paciente");
            System.out.println("5. Excluir Paciente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> buscarPaciente();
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


        System.out.println("\n--- Cadastrar Paciente ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine().trim();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data;
        System.out.print("Data de Nascimento (dd/MM/yyyy): ");
        String dt_nascimento = scanner.nextLine();

        try {
            data = LocalDate.parse(dt_nascimento, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Formato de data inválido / Digite novamente");
            return;
        }

        pacienteController.cadastrarPaciente(nome, cpf, data);
        System.out.println("✓Paciente cadastrado com sucesso!");
    }

    public void listar() throws Exception{

        System.out.println("\n--- Lista de Pacientes ---");
        List<Paciente> pacientes = pacienteController.listarPacientes();

        if (pacientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            pacientes.forEach(System.out::println);
        }
    }

    public void buscarPaciente() throws Exception{
        System.out.println("\n--- Busca de Paciente ---");
        System.out.print("Informe o CPF do Paciente a buscar: ");
        String cpf = scanner.nextLine().trim();

        Paciente paciente = pacienteController.buscarPaciente(cpf);

        if (paciente == null) {
            System.out.println("Paciente não encontrado com o CPF informado.");
            return;
        }

        System.out.println(paciente);
    }

    public void atualizar() throws Exception{

        System.out.println("\n--- Atualizar Paciente ---");
        System.out.print("Informe o CPF do paciente a atualizar: ");
        String cpfPaciente = scanner.nextLine().trim();

        Paciente pacienteExistente = pacienteController.buscarPaciente(cpfPaciente);
        if (pacienteExistente == null) {
            System.out.println("Paciente não encontrado com o CPF informado.");
            return;
        }
        

        System.out.print("Novo Nome (" + pacienteExistente.getNome() + "): ");
        String nome = scanner.nextLine();
        if (nome.isBlank()) nome = pacienteExistente.getNome();

        System.out.print("Novo CPF (" + pacienteExistente.getCpfMascarado() + "): ");
        String cpf = scanner.nextLine();
        if (cpf.isBlank()) cpf = pacienteExistente.getCpf();

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.print("Nova Data de Nascimento (dd/MM/yyyy) (" + pacienteExistente.getDataNascimento().format(fmt) + "): ");
        String entrada = scanner.nextLine();
        LocalDate dt_nascimento;
        if (entrada.isBlank()) {
            dt_nascimento = pacienteExistente.getDataNascimento();   // mantém a atual
        } else {
            dt_nascimento = LocalDate.parse(entrada, fmt);             // converte o que foi digitado
        }

        int id = pacienteExistente.getId();
        boolean sucesso = pacienteController.atualizarPaciente(id, nome, cpf, dt_nascimento);
        if (sucesso) {
            System.out.println("✓ Paciente atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar o paciente.");
        }
    }

    public void excluir() throws Exception{

        System.out.println("\n--- Excluir Paciente ---");
        System.out.print("Informe o CPF do Paciente a excluir: ");
        String cpf = scanner.nextLine().trim();

        boolean sucesso = pacienteController.deletarPaciente(cpf);
        if (sucesso) {
            System.out.println("✓ Paciente excluído com sucesso!");
        } else {
            System.out.println("Paciente não encontrado ou erro ao excluir.");
        }	    

    }        
    
}
