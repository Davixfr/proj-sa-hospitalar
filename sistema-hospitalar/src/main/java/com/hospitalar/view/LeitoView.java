package com.hospitalar.view;

import java.util.List;
import java.util.Scanner;

import com.hospitalar.controller.LeitoController;
import com.hospitalar.model.Leito;

public class LeitoView {

    private final LeitoController leitoController;
    private final Scanner scanner;

    public LeitoView() {
        leitoController = new LeitoController();
        scanner = new Scanner(System.in);
    }

    public void exibirMenu(){
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== GERENCIADOR DE LEITOS ==========");
            System.out.println("1. Cadastrar Leito");
            System.out.println("2. Listar Leitos");
            System.out.println("3. Listar Leitos Disponíveis");
            System.out.println("4. Buscar Leito");
            System.out.println("5. Atualizar Leito");
            System.out.println("6. Excluir Leito");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> listarDisponiveis();
                    case 4 -> buscarLeito();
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


        System.out.println("\n--- Cadastrar Leito ---");
        System.out.print("Numero do Quarto: ");
        String nrQuarto = scanner.nextLine().trim();

        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();

        leitoController.cadastrarLeito(nrQuarto, tipo);

        System.out.println("Leito cadastrado com sucesso!");
    }

    public void listar() throws Exception{

        System.out.println("\n--- Lista de Leitos ---");
        List<Leito> leitos = leitoController.listarLeitos();

        if (leitos.isEmpty()) {
            System.out.println("Nenhum leito cadastrado.");
        } else {
            leitos.forEach(System.out::println);
        }
    }

    public void listarDisponiveis() throws Exception{

        System.out.println("\n--- Leitos Disponíveis ---");
        List<Leito> leitos = leitoController.listarLeitosDisponiveis();

        if (leitos.isEmpty()) {
            System.out.println("Nenhum leito disponível no momento.");
        } else {
            leitos.forEach(System.out::println);
        }
    }

    public void buscarLeito() throws Exception{
        System.out.println("\n--- Busca de Leito ---");
        System.out.print("Informe o número do Leito a buscar: ");
        String nrLeito = scanner.nextLine().trim();

        Leito leito = leitoController.buscarLeito(nrLeito);

        if (leito == null) {
            System.out.println("Leito não encontrado com o número informado.");
            return;
        }

        System.out.println(leito);
    }

    public void atualizar() throws Exception{

        System.out.println("\n--- Atualizar Leito ---");
        System.out.print("Informe o número do leito a atualizar: ");
        String nrLeito = scanner.nextLine().trim();

        Leito leitoExistente = leitoController.buscarLeito(nrLeito);
        if (leitoExistente == null) {
            System.out.println("Leito não encontrado com o número informado.");
            return;
        }

        System.out.print("Novo Número do Quarto (" + leitoExistente.getNumeroQuarto() + "): ");
        String nrQuarto = scanner.nextLine().trim();
        if (nrQuarto.isBlank()) nrQuarto = leitoExistente.getNumeroQuarto();

        System.out.print("Novo Tipo (" + leitoExistente.getTipo() + "): ");
        String tipo = scanner.nextLine();
        if (tipo.isBlank()) tipo = leitoExistente.getTipo();

        boolean sucesso = leitoController.atualizarLeito(nrLeito, nrQuarto, tipo);
        if (sucesso) {
            System.out.println("✓ Leito atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar o leito.");
        }
    }

    public void excluir() throws Exception{

        System.out.println("\n--- Excluir Leito ---");
        System.out.print("Informe o número do Leito a excluir: ");
        String nrLeito = scanner.nextLine().trim();

        boolean sucesso = leitoController.deletarLeito(nrLeito);
        if (sucesso) {
            System.out.println("✓ Leito excluído com sucesso!");
        } else {
            System.out.println("Leito não encontrado ou erro ao excluir.");
        }	    

    }        
    
}
