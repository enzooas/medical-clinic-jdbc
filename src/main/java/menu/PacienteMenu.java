package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Paciente;
import service.PacienteService;

public class PacienteMenu extends MenuBase {

    private final PacienteService pacienteService;

    public PacienteMenu(Scanner sc, PacienteService pacienteService) {
        super(sc);
        this.pacienteService = pacienteService;
    }

    @Override
    public void exibirMenu() {

        int option;

        do {
            showMenu();
            option = readInt("Escolha uma opção: ");
            System.out.println();

            switch (option) {
            case 1:
                listarPacientes();
                break;
            case 2:
                buscarPaciente();
                break;
            case 3:
                cadastrarPaciente();
                break;
            case 4:
                atualizarPaciente();
                break;
            case 5:
                excluirPaciente();
                break;
            case 0:
                System.out.println("Voltando...");
                break;
            default:
                System.out.println("Opção inválida.");
            }
            if (option != 0) {
                pause();
            }
        } while (option != 0);
    }
    private void showMenu() {
    
    	printMenu(
        	    "Pacientes",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarPacientes() {

        try {
            List<Paciente> pacientes = pacienteService.listarTodos();

            if (pacientes.isEmpty()) {
                System.out.println("Nenhum paciente encontrado.");
                return;
            }

            for (Paciente paciente : pacientes) {
                System.out.println("========================================");
                System.out.println(paciente);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar pacientes.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarPaciente() {

        try {
            int id = readInt("ID do paciente: ");
            Paciente paciente = pacienteService.buscarPorId(id);

            if (paciente == null) {
                System.out.println("Paciente não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(paciente);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar paciente.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarPaciente() {

        try {
            Paciente paciente = new Paciente();

            paciente.setNome(readText("Nome: "));
            paciente.setCpf(readText("CPF: "));

            int id = pacienteService.cadastrar(paciente);

            System.out.println();
            System.out.println("Paciente cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar paciente.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarPaciente() {

        try {
            int id = readInt("ID do paciente: ");

            Paciente paciente = pacienteService.buscarPorId(id);

            if (paciente == null) {
                System.out.println("Paciente não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + paciente.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                paciente.setNome(nome);
            }

            System.out.println("CPF atual: " + paciente.getCpf());
            
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine().trim();

            if (!cpf.isBlank()) {
                paciente.setCpf(cpf);
            }

            pacienteService.atualizar(paciente);
            System.out.println();
            System.out.println("Paciente atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar paciente.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirPaciente() {

        try {
            int id = readInt("ID do paciente: ");
            Paciente paciente = pacienteService.buscarPorId(id);

            if (paciente == null) {
                System.out.println("Paciente não encontrado.");
                return;
            }
            System.out.println(paciente);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                pacienteService.excluir(id);
                System.out.println("Paciente excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir paciente.");
            System.out.println(e.getMessage());
        }
    }
}