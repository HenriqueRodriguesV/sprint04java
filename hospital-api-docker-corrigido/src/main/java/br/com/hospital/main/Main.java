package br.com.hospital.main;

import br.com.hospital.beans.Paciente;
import br.com.hospital.dao.PacienteDAO;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static PacienteDAO pacienteDAO = new PacienteDAO();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n==== MENU HOSPITAL ====");
            System.out.println("1 - Cadastrar Paciente");
            System.out.println("2 - Listar Pacientes");
            System.out.println("3 - Atualizar Paciente");
            System.out.println("4 - Remover Paciente");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: cadastrarPaciente(); break;
                case 2: listarPacientes(); break;
                case 3: atualizarPaciente(); break;
                case 4: removerPaciente(); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("⚠ Opção inválida!"); break;
            }
        } while (opcao != 0);
    }

    private static void cadastrarPaciente() {
        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Idade: ");
        int idade = sc.nextInt(); sc.nextLine();

        Paciente paciente = new Paciente(id, nome, idade);
        try {
            pacienteDAO.cadastrar(paciente);
        } catch (java.sql.SQLException e) {
            System.err.println("Erro ao cadastrar paciente: " + e.getMessage());
        }
    }

    private static void listarPacientes() {
        System.out.println("\n📋 Lista de Pacientes:");
        try {
            pacienteDAO.listar().forEach(System.out::println);
        } catch (java.sql.SQLException e) {
            System.err.println("Erro ao listar pacientes: " + e.getMessage());
        }
    }

    private static void atualizarPaciente() {
        System.out.print("Informe o ID para atualizar: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Novo Nome: ");
        String nome = sc.nextLine();
        System.out.print("Nova Idade: ");
        int idade = sc.nextInt(); sc.nextLine();

        Paciente atualizado = new Paciente(id, nome, idade);
        try {
            pacienteDAO.atualizar(atualizado);
        } catch (java.sql.SQLException e) {
            System.err.println("Erro ao atualizar paciente: " + e.getMessage());
        }
    }

    private static void removerPaciente() {
        System.out.print("Informe o ID para remover: ");
        int id = sc.nextInt(); sc.nextLine();
        try {
            pacienteDAO.remover(id);
        } catch (java.sql.SQLException e) {
            System.err.println("Erro ao remover paciente: " + e.getMessage());
        }
    }
}
