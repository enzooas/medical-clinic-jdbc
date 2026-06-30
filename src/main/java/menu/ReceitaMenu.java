package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Receita;
import service.ReceitaService;

public class ReceitaMenu extends MenuBase {

    private final ReceitaService receitaService;

    public ReceitaMenu(Scanner sc, ReceitaService receitaService) {
        super(sc);
        this.receitaService = receitaService;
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
                buscarReceita();
                break;
            case 2:
                cadastrarReceita();
                break;
            case 3:
                atualizarReceita();
                break;
            case 4:
                excluirReceita();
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
        	    "Receitas",
        	    "1 - Buscar por ID",
        	    "2 - Cadastrar",
        	    "3 - Atualizar",
        	    "4 - Excluir",
        	    "0 - Voltar"
        );
    }

    private void buscarReceita() {

        try {
            int id = readInt("ID da receita: ");
            Receita receita = receitaService.buscarPorId(id);

            if (receita == null) {
                System.out.println("Receita não encontrada.");
                return;
            }
            System.out.println("========================================");
            System.out.println(receita);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar receita.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarReceita() {

        try {
            Receita receita = new Receita();

            receita.setNome(readText("Nome: "));
            receita.setCpf(readText("CPF: "));

            int id = receitaService.cadastrar(receita);

            System.out.println();
            System.out.println("Receita cadastrada com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar receita.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarReceita() {

        try {
            int id = readInt("ID da receita: ");

            Receita receita = receitaService.buscarPorId(id);

            if (receita == null) {
                System.out.println("Receita não encontrada.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + receita.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                receita.setNome(nome);
            }

            System.out.println("CPF atual: " + receita.getCpf());
            
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine().trim();

            if (!cpf.isBlank()) {
                receita.setCpf(cpf);
            }

            receitaService.atualizar(receita);
            System.out.println();
            System.out.println("Receita atualizada com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar receita.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirReceita() {

        try {
            int id = readInt("ID da receita: ");
            Receita receita = receitaService.buscarPorId(id);

            if (receita == null) {
                System.out.println("Receita não encontrada.");
                return;
            }
            System.out.println(receita);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                receitaService.excluir(id);
                System.out.println("Receita excluída com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir receita.");
            System.out.println(e.getMessage());
        }
    }
}
