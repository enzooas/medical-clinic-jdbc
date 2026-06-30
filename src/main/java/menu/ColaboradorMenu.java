package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Colaborador;
import service.ColaboradorService;

public class ColaboradorMenu extends MenuBase {

    private final ColaboradorService colaboradorService;

    public ColaboradorMenu(Scanner sc, ColaboradorService colaboradorService) {
        super(sc);
        this.colaboradorService = colaboradorService;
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
                listarColaboradores();
                break;
            case 2:
                buscarColaborador();
                break;
            case 3:
                cadastrarColaborador();
                break;
            case 4:
                atualizarColaborador();
                break;
            case 5:
                excluirColaborador();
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
        	    "Colaboradores",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarColaboradores() {

        try {
            List<Colaborador> colaboradores = colaboradorService.listarTodos();

            if (colaboradores.isEmpty()) {
                System.out.println("Nenhum colaborador encontrado.");
                return;
            }

            for (Colaborador colaborador : colaboradores) {
                System.out.println("========================================");
                System.out.println(colaborador);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar colaboradores.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarColaborador() {

        try {
            int id = readInt("ID do colaborador: ");
            Colaborador colaborador = colaboradorService.buscarPorId(id);

            if (colaborador == null) {
                System.out.println("Colaborador não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(colaborador);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar colaborador.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarColaborador() {

        try {
            Colaborador colaborador = new Colaborador();

            colaborador.setNome(readText("Nome: "));
            colaborador.setCpf(readText("CPF: "));

            int id = colaboradorService.cadastrar(colaborador);

            System.out.println();
            System.out.println("Colaborador cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar colaborador.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarColaborador() {

        try {
            int id = readInt("ID do colaborador: ");

            Colaborador colaborador = colaboradorService.buscarPorId(id);

            if (colaborador == null) {
                System.out.println("Colaborador não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + colaborador.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                colaborador.setNome(nome);
            }

            System.out.println("CPF atual: " + colaborador.getCpf());
            
            System.out.print("Novo CPF: ");
            String cpf = sc.nextLine().trim();

            if (!cpf.isBlank()) {
                colaborador.setCpf(cpf);
            }

            colaboradorService.atualizar(colaborador);
            System.out.println();
            System.out.println("Colaborador atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar colaborador.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirColaborador() {

        try {
            int id = readInt("ID do colaborador: ");
            Colaborador colaborador = colaboradorService.buscarPorId(id);

            if (colaborador == null) {
                System.out.println("Colaborador não encontrado.");
                return;
            }
            System.out.println(colaborador);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                colaboradorService.excluir(id);
                System.out.println("Colaborador excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir colaborador.");
            System.out.println(e.getMessage());
        }
    }
}