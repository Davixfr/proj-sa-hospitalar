package com.hospitalar;

import java.util.Scanner;

import com.hospitalar.view.InternacaoView;
import com.hospitalar.view.LeitoView;
import com.hospitalar.view.MedicoView;
import com.hospitalar.view.PacienteView;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PacienteView viewPaciente = new PacienteView();
        MedicoView viewMedico = new MedicoView();
        LeitoView viewLeito = new LeitoView();
        InternacaoView viewInternacao = new InternacaoView();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n========== SISTEMA HOSPITALAR ==========");
            System.out.println("1. Gerenciar Pacientes");
            System.out.println("2. Gerenciar Médicos");
            System.out.println("3. Gerenciar Leitos");
            System.out.println("4. Gerenciar Internações");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> viewPaciente.exibirMenu();
                    case 2 -> viewMedico.exibirMenu();
                    case 3 -> viewLeito.exibirMenu();
                    case 4 -> viewInternacao.exibirMenu();
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite apenas números válidos.");
            }
        }

        scanner.close();
    }
}
