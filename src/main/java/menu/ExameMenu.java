package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Exame;
import service.ExameService;

public class ExameMenu extends MenuBase {

    private final ExameService exameService;

    public ExameMenu(Scanner sc, ExameService exameService) {
        super(sc);
        this.exameService = exameService;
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
                listarExames();
                break;
            case 2:
                buscarExame();
                break;
            case 3:
                cadastrarExame();
                break;
            case 4:
                atualizarExame();
                break;
            case 5:
                excluirExame();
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
        	    "Exames",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarExames() {

        try {
            List<Exame> exames = exameService.listarTodos();

            if (exames.isEmpty()) {
                System.out.println("Nenhum exame encontrado.");
                return;
            }

            for (Exame exame : exames) {
                System.out.println("========================================");
                System.out.println(exame);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar exames.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarExame() {

        try {
            int id = readInt("ID do exame: ");
            Exame exame = exameService.buscarPorId(id);

            if (exame == null) {
                System.out.println("Exame não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(exame);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar exame.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarExame() {

        try {
            Exame exame = new Exame();

            exame.setNome(readText("Nome: "));
            exame.setCpf(readText("CPF: "));

            int id = exameService.cadastrar(exame);

            System.out.println();
            System.out.println("Exame cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar exame.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarExame() {

        try {
            int id = readInt("ID do exame: ");

            Exame exame = exameService.buscarPorId(id);

            if (exame == null) {
                System.out.println("Exame não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + exame.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                exame.setNome(nome);
            }

            System.out.println("CPF atual: " + exame.getCpf());
            
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine().trim();

            if (!cpf.isBlank()) {
                exame.setCpf(cpf);
            }

            exameService.atualizar(exame);
            System.out.println();
            System.out.println("Exame atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar exame.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirExame() {

        try {
            int id = readInt("ID do exame: ");
            Exame exame = exameService.buscarPorId(id);

            if (exame == null) {
                System.out.println("Exame não encontrado.");
                return;
            }
            System.out.println(exame);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                exameService.excluir(id);
                System.out.println("Exame excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir exame.");
            System.out.println(e.getMessage());
        }
    }
}
