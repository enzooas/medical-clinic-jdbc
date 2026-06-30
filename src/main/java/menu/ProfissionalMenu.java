package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Profissional;
import service.ProfissionalService;

public class ProfissionalMenu extends MenuBase {

    private final ProfissionalService profissionalService;

    public ProfissionalMenu(Scanner sc, ProfissionalService profissionalService) {
        super(sc);
        this.profissionalService = profissionalService;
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
                listarProfissionais();
                break;
            case 2:
                buscarProfissional();
                break;
            case 3:
                cadastrarProfissional();
                break;
            case 4:
                atualizarProfissional();
                break;
            case 5:
                excluirProfissional();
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
        	    "Profissionais",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarProfissionais() {

        try {
            List<Profissional> profissionais = profissionalService.listarTodos();

            if (profissionais.isEmpty()) {
                System.out.println("Nenhum profissional encontrado.");
                return;
            }

            for (Profissional profissional : profissionais) {
                System.out.println("========================================");
                System.out.println(profissional);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar profissionais.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarProfissional() {

        try {
            int id = readInt("ID do profissional: ");
            Profissional profissional = profissionalService.buscarPorId(id);

            if (profissional == null) {
                System.out.println("Profissional não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(profissional);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar profissional.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarProfissional() {

        try {
            Profissional profissional = new Profissional();

            profissional.setNome(readText("Nome: "));
            profissional.setCpf(readText("CPF: "));

            int id = profissionalService.cadastrar(profissional);

            System.out.println();
            System.out.println("Profissional cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar profissional.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarProfissional() {

        try {
            int id = readInt("ID do profissional: ");

            Profissional profissional = profissionalService.buscarPorId(id);

            if (profissional == null) {
                System.out.println("Profissional não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + profissional.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                profissional.setNome(nome);
            }

            System.out.println("CPF atual: " + profissional.getCpf());
            
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine().trim();

            if (!cpf.isBlank()) {
                profissional.setCpf(cpf);
            }

            profissionalService.atualizar(profissional);
            System.out.println();
            System.out.println("Profissional atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar profissional.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirProfissional() {

        try {
            int id = readInt("ID do profissional: ");
            Profissional profissional = profissionalService.buscarPorId(id);

            if (profissional == null) {
                System.out.println("Profissional não encontrado.");
                return;
            }
            System.out.println(profissional);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                profissionalService.excluir(id);
                System.out.println("Profissional excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir profissional.");
            System.out.println(e.getMessage());
        }
    }
}
