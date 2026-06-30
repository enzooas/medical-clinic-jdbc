package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Especialidade;
import service.EspecialidadeService;

public class EspecialidadeMenu extends MenuBase {

    private final EspecialidadeService especialidadeService;

    public EspecialidadeMenu(Scanner sc, EspecialidadeService especialidadeService) {
        super(sc);
        this.especialidadeService = especialidadeService;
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
                listarEspecialidades();
                break;
            case 2:
                buscarEspecialidade();
                break;
            case 3:
                cadastrarEspecialidade();
                break;
            case 4:
                atualizarEspecialidade();
                break;
            case 5:
                excluirEspecialidade();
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
        	    "Especialidades",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarEspecialidades() {

        try {
            List<Especialidade> especialidades = especialidadeService.listarTodos();

            if (especialidades.isEmpty()) {
                System.out.println("Nenhuma especialidade encontrada.");
                return;
            }

            for (Especialidade especialidade : especialidades) {
                System.out.println("========================================");
                System.out.println(especialidade);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar especialidades.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarEspecialidade() {

        try {
            int id = readInt("ID da especialidade: ");
            Especialidade especialidade = especialidadeService.buscarPorId(id);

            if (especialidade == null) {
                System.out.println("Especialidade não encontrada.");
                return;
            }
            System.out.println("========================================");
            System.out.println(especialidade);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar especialidade.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarEspecialidade() {

        try {
            Especialidade especialidade = new Especialidade();

            especialidade.setNome(readText("Nome: "));
         
            int id = especialidadeService.cadastrar(especialidade);

            System.out.println();
            System.out.println("Especialidade cadastrada com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar especialidade.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarEspecialidade() {

        try {
            int id = readInt("ID da especialidade: ");

            Especialidade especialidade = especialidadeService.buscarPorId(id);

            if (especialidade == null) {
                System.out.println("Especialidade não encontrada.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + especialidade.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                especialidade.setNome(nome);
            }

            especialidadeService.atualizar(especialidade);
            System.out.println();
            System.out.println("Especialidade atualizada com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar especialidade.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirEspecialidade() {

        try {
            int id = readInt("ID da especialidade: ");
            Especialidade especialidade = especialidadeService.buscarPorId(id);

            if (especialidade == null) {
                System.out.println("Especialidade não encontrada.");
                return;
            }
            System.out.println(especialidade);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                especialidadeService.excluir(id);
                System.out.println("Especialidade excluída com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir especialidade.");
            System.out.println(e.getMessage());
        }
    }
}
