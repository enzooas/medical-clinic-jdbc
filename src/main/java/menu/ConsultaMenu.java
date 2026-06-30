package menu;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Consulta;
import service.ConsultaService;

public class ConsultaMenu extends MenuBase {

    private final ConsultaService consultaService;

    public ConsultaMenu(Scanner sc, ConsultaService consultaService) {
        super(sc);
        this.consultaService = consultaService;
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
                listarPorMes();
                break;
            case 2:
                listarPorProntuario();
                break;
            case 3:
                buscarConsulta();
                break;
            case 4:
                cadastrarConsulta();
                break;
            case 5:
                atualizarConsulta();
                break;
            case 6:
                excluirConsulta();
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
        	    "Consultas",
        	    "1 - Listar por mês",
        	    "2 - Listar por prontuário",
        	    "3 - Buscar por ID",
        	    "4 - Cadastrar",
        	    "5 - Atualizar",
        	    "6 - Excluir",
        	    "0 - Voltar"
        );
    }
    
    private void listarPorMes() {

        try {
        	int mes = readInt("Mês: ");
            int ano = readInt("Ano: ");
            
            List<Consulta> consultas = consultaService.listarPorMes(mes, ano);

            if (consultas.isEmpty()) {
                System.out.println("Nenhuma consulta encontrada.");
                return;
            }

            for (Consulta consulta : consultas) {
                System.out.println("========================================");
                System.out.println(consulta);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar consultas.");
            System.out.println(e.getMessage());
        }
    }
    
    private void listarPorProntuario() {

        try {
        	int id = readInt("ID do prontuário: ");
        	
            List<Consulta> consultas = consultaService.listarPorProntuario(id);

            if (consultas.isEmpty()) {
                System.out.println("Nenhuma consulta encontrada.");
                return;
            }

            for (Consulta consulta : consultas) {
                System.out.println("========================================");
                System.out.println(consulta);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar consultas.");
            System.out.println(e.getMessage());
        }
    }

    private void buscarConsulta() {

        try {
            int id = readInt("ID da consulta: ");
            Consulta consulta = consultaService.buscarPorId(id);

            if (consulta == null) {
                System.out.println("Consulta não encontrada.");
                return;
            }
            System.out.println("========================================");
            System.out.println(consulta);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao buscar consulta.");
            System.out.println(e.getMessage());
        }
    }

    private void cadastrarConsulta() {

        try {
            Consulta consulta = new Consulta();

            consulta.setIdAgendamento(readInt("ID do agendamento: "));
            consulta.setIdProntuario(readInt("ID do prontuário: "));
            
            System.out.print("Data da consulta (yyyy-MM-dd:): ");
            consulta.setDtConsulta(java.time.LocalDateTime.parse(sc.nextLine()));

            int id = consultaService.cadastrar(consulta);

            System.out.println();
            System.out.println("Consulta cadastrada com sucesso!");
            System.out.println("ID: " + id);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar consulta.");
            System.out.println(e.getMessage());
        }
    }

    private void atualizarConsulta() {

        try {
            int id = readInt("ID da consulta: ");

            Consulta consulta = consultaService.buscarPorId(id);

            if (consulta == null) {
                System.out.println("Consulta não encontrada.");
                return;
            }

            System.out.println();
            System.out.println("Deixe em branco para manter o valor atual.");

            System.out.println("Data atual: " + consulta.getDtConsulta());
            System.out.print("Nova data (yyyy-MM-dd): ");

            String data = sc.nextLine().trim();

            if (!data.isBlank()) {
                consulta.setDtConsulta(java.time.LocalDateTime.parse(data));
            }

            consultaService.atualizar(consulta);
            
            System.out.println();
            System.out.println("Consulta atualizada com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar consulta.");
            System.out.println(e.getMessage());
        }
    }

    private void excluirConsulta() {

        try {
            int id = readInt("ID da consulta: ");
            Consulta consulta = consultaService.buscarPorId(id);

            if (consulta == null) {
                System.out.println("Consulta não encontrada.");
                return;
            }
            System.out.println(consulta);

            System.out.println();
            String resposta = readText("Confirma exclusão? (S/N): ");

            if (resposta.equalsIgnoreCase("S")) {
                consultaService.excluir(id);
                System.out.println("Consulta excluída com sucesso.");
            } else {
                System.out.println("Operação cancelada.");
            }
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir consulta.");
            System.out.println(e.getMessage());
        }
    }
}