package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Agendamento;
import service.AgendamentoService;

public class AgendamentoMenu extends MenuBase {

    private final AgendamentoService agendamentoService;

    public AgendamentoMenu(Scanner sc, AgendamentoService agendamentoService) {
        super(sc);
        this.agendamentoService = agendamentoService;
    }

    @Override
    public void exibirMenu() {

        int option;

        do {
            printMenu();
            option = readInt("Escolha uma opção: ");
            System.out.println();

            switch (option) {
            case 1:
                listarAgendamentos();
                break;
            case 2:
                buscarAgendamento();
                break;
            case 3:
                cadastrarAgendamento();
                break;
            case 4:
                atualizarAgendamento();
                break;
            case 5:
                excluirAgendamento();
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

    private void printMenu() {

        printMenu(
                "Agendamentos",
                "1 - Listar",
                "2 - Buscar por ID",
                "3 - Cadastrar",
                "4 - Atualizar",
                "5 - Excluir",
                "0 - Voltar");
    }

    private void listarAgendamentos() {

        try {

            List<Agendamento> agendamentos = agendamentoService.listarTodos();

            if (agendamentos.isEmpty()) {
                System.out.println("Nenhum agendamento encontrado.");
                return;
            }

            for (Agendamento agendamento : agendamentos) {
                System.out.println("========================================");
                System.out.println(agendamento);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar agendamentos.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarAgendamento() {

        try {

            int id = readInt("ID do agendamento: ");

            Agendamento agendamento = agendamentoService.buscarPorId(id);

            if (agendamento == null) {
                System.out.println("Agendamento não encontrado.");
                return;
            }

            System.out.println("========================================");
            System.out.println(agendamento);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar agendamento.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarAgendamento() {

        try {

            Agendamento agendamento = new Agendamento();

            agendamento.setIdPaciente(readInt("ID do paciente: "));
            agendamento.setIdProfissional(readInt("ID do profissional: "));
            agendamento.setIdColaborador(readInt("ID do colaborador: "));

            System.out.print("Data e hora (yyyy-MM-ddTHH:mm): ");
            agendamento.setDataHora(java.time.LocalDateTime.parse(sc.nextLine()));

            agendamento.setStatus(readText("Status: "));

            int id = agendamentoService.cadastrar(agendamento);

            System.out.println();
            System.out.println("Agendamento cadastrado com sucesso!");
            System.out.println("ID: " + id);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar agendamento.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarAgendamento() {

        try {

            int id = readInt("ID do agendamento: ");

            Agendamento agendamento = agendamentoService.buscarPorId(id);

            if (agendamento == null) {
                System.out.println("Agendamento não encontrado.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Status atual: " + agendamento.getStatus());
            System.out.print("Novo status: ");

            String status = sc.nextLine().trim();

            if (!status.isBlank()) {
                agendamento.setStatus(status);
            }

            agendamentoService.atualizar(agendamento);

            System.out.println();
            System.out.println("Agendamento atualizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar agendamento.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirAgendamento() {

        try {

            int id = readInt("ID do agendamento: ");

            Agendamento agendamento = agendamentoService.buscarPorId(id);

            if (agendamento == null) {
                System.out.println("Agendamento não encontrado.");
                return;
            }

            System.out.println(agendamento);
            System.out.println();

            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {

                agendamentoService.excluir(id);

                System.out.println("Agendamento excluído com sucesso.");

            } else {
                System.out.println("Operação cancelada.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao excluir agendamento.");
            System.out.println(e.getMessage());
        }
    }
}
