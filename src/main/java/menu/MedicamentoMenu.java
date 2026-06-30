package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Medicamento;
import service.MedicamentoService;

public class MedicamentoMenu extends MenuBase {

    private final MedicamentoService medicamentoService;

    public MedicamentoMenu(Scanner sc, MedicamentoService medicamentoService) {
        super(sc);
        this.medicamentoService = medicamentoService;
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
                listarMedicamentos();
                break;
            case 2:
                buscarMedicamento();
                break;
            case 3:
                cadastrarMedicamento();
                break;
            case 4:
                atualizarMedicamento();
                break;
            case 5:
                excluirMedicamento();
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
        	    "Medicamentos",
        	    "1 - Listar",
        	    "2 - Buscar por ID",
        	    "3 - Cadastrar",
        	    "4 - Atualizar",
        	    "5 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarMedicamentos() {

        try {
            List<Medicamento> medicamentos = medicamentoService.listarTodos();

            if (medicamentos.isEmpty()) {
                System.out.println("Nenhum medicamento encontrado.");
                return;
            }

            for (Medicamento medicamento : medicamentos) {
                System.out.println("========================================");
                System.out.println(medicamento);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar medicamentos.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarMedicamento() {

        try {
            int id = readInt("ID do medicamento: ");
            Medicamento medicamento = medicamentoService.buscarPorId(id);

            if (medicamento == null) {
                System.out.println("Medicamento não encontrado.");
                return;
            }
            System.out.println("========================================");
            System.out.println(medicamento);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar medicamento.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarMedicamento() {

        try {
            Medicamento medicamento = new Medicamento();

            medicamento.setNome(readText("Nome: "));
            medicamento.setPrincipioAtivo(readText("Princípio ativo: "));
            medicamento.setConcentracao(readText("Concentração: "));
            medicamento.setFormaFarm(readText("Forma farmacêutica: "));

            int id = medicamentoService.cadastrar(medicamento);

            System.out.println();
            System.out.println("Medicamento cadastrado com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar medicamento.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarMedicamento() {

        try {
            int id = readInt("ID do medicamento: ");

            Medicamento medicamento = medicamentoService.buscarPorId(id);

            if (medicamento == null) {
                System.out.println("Medicamento não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Nome atual: " + medicamento.getNome());
            
            System.out.print("Novo nome: ");
            String nome = sc.nextLine().trim();

            if (!nome.isBlank()) {
                medicamento.setNome(nome);
            }

            System.out.println("Princípio ativo atual: " + medicamento.getPrincipioAtivo());
            
            System.out.print("Novo princípio ativo: ");
            String principioAtivo = sc.nextLine().trim();

            if (!principioAtivo.isBlank()) {
                medicamento.setPrincipioAtivo(principioAtivo);
            }
            
            System.out.println("Concentração atual: " + medicamento.getConcentracao());
            
            System.out.print("Nova concentração: ");
            String concentracao = sc.nextLine().trim();

            if (!concentracao.isBlank()) {
                medicamento.setConcentracao(concentracao);
            }
            
            System.out.println("Forma farmacêutica atual: " + medicamento.getFormaFarm());
            
            System.out.print("Nova forma farmacêutica: ");
            String formaFarm = sc.nextLine().trim();

            if (!formaFarm.isBlank()) {
                medicamento.setFormaFarm(formaFarm);
            }

            medicamentoService.atualizar(medicamento);
            System.out.println();
            System.out.println("Medicamento atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar medicamento.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirMedicamento() {

        try {
            int id = readInt("ID do medicamento: ");
            Medicamento medicamento = medicamentoService.buscarPorId(id);

            if (medicamento == null) {
                System.out.println("Medicamento não encontrado.");
                return;
            }
            System.out.println(medicamento);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                medicamentoService.excluir(id);
                System.out.println("Medicamento excluído com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir medicamento.");
            System.out.println(e.getMessage());
        }
    }
}
