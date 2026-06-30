package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.TipoExame;
import service.TipoExameService;

public class TipoExameMenu extends MenuBase {

    private final TipoExameService tipoExameService;

    public TipoExameMenu(Scanner sc, TipoExameService tipoExameService) {
        super(sc);
        this.tipoExameService = tipoExameService;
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
                listarTipoExames();
                break;
            case 2:
                buscarTipoExame();
                break;
            case 3:
                cadastrarTipoExame();
                break;
            case 4:
                atualizarTipoExame();
                break;
            case 5:
                excluirTipoExame();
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
        	    "TipoExames",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarTipoExames() {

        try {
            List<TipoExame> tipoExames = tipoExameService.listarTodos();

            if (tipoExames.isEmpty()) {
                System.out.println("Nenhum tipo de exame encontrado.");
                return;
            }

            for (TipoExame tipoExame : tipoExames) {
                System.out.println("========================================");
                System.out.println(tipoExame);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar tipo de exames.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarTipoExame() {

        try {
            int id = readInt("ID do tipo de exame: ");
            TipoExame tipoExame = tipoExameService.buscarPorId(id);

            if (tipoExame == null) {
                System.out.println("Tipo de exame não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(tipoExame);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar tipo de exame.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarTipoExame() {

        try {
            TipoExame tipoExame = new TipoExame();

            tipoExame.setNome(readText("Nome: "));
            tipoExame.setDescricao(readText("Descrição: "));

            int id = tipoExameService.cadastrar(tipoExame);

            System.out.println();
            System.out.println("Tipo de exame cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar tipo de exame.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarTipoExame() {

        try {
            int id = readInt("ID do tipo de exame: ");

            TipoExame tipoExame = tipoExameService.buscarPorId(id);

            if (tipoExame == null) {
                System.out.println("Tipo de exame não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + tipoExame.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                tipoExame.setNome(nome);
            }

            System.out.println("Descrição atual: " + tipoExame.getDescricao());
            
            System.out.print("Nova descrição: ");
            String descricao = sc.nextLine().trim();

            if (!descricao.isBlank()) {
                tipoExame.setDescricao(descricao);
            }

            tipoExameService.atualizar(tipoExame);
            System.out.println();
            System.out.println("Tipo de exame atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar tipo de exame.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirTipoExame() {

        try {
            int id = readInt("ID do tipo de exame: ");
            TipoExame tipoExame = tipoExameService.buscarPorId(id);

            if (tipoExame == null) {
                System.out.println("Tipo de exame não encontrado.");
                return;
            }
            System.out.println(tipoExame);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                tipoExameService.excluir(id);
                System.out.println("Tipo de exame excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir tipo de exame.");
            System.out.println(e.getMessage());
        }
    }
}
