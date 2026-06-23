package application;

import java.sql.SQLException;
import java.util.Scanner;

import dao.AgendamentoDAO;
import dao.ColaboradorDAO;
import dao.ConsultaDAO;
import dao.ExameDAO;
import dao.PacienteDAO;
import dao.ProfissionalDAO;
import dao.ReceitaDAO;
import model.Agendamento;
import model.Colaborador;
import model.Consulta;
import model.Exame;
import model.Paciente;
import model.Profissional;
import model.Receita;
import model.Receita.ItemReceita;

public class Main {

	public static void main(String[] args) throws SQLException {
		Scanner sc = new Scanner(System.in);
		int opc = -1;

		while (opc != 0) {
			System.out.println("===== CLÍNICA MÉDICA =====");
			System.out.println("1 - Listar pacientes");
			System.out.println("2 - Listar profissionais");
			System.out.println("3 - Listar colaboradores");
			System.out.println("4 - Listar agendamentos");
			System.out.println("5 - Consultar prontuário");
			System.out.println("6 - Consultar receita");
			System.out.println("7 - Consultas do mês");
			System.out.println("8 - Listar exames da consulta");
			System.out.println("0 - Sair");
			System.out.println("Opção:");
			opc = sc.nextInt();
			
			switch (opc) {
			case 1: // Pacientes
				PacienteDAO pacDao = new PacienteDAO();

				if (pacDao.listarTodos().isEmpty()) {
				    System.out.println("Nenhum paciente encontrado.");
				} else {
				    for (Paciente p : pacDao.listarTodos()) {
				        System.out.println(p);
				    }
				}
				break;
			case 2: // Profissionais
				ProfissionalDAO proDao = new ProfissionalDAO();

				for (Profissional p : proDao.listarTodos()) {
					System.out.println(p);
				}
				break;
			case 3: // Colaboradores
				ColaboradorDAO colDao = new ColaboradorDAO();

				for (Colaborador c : colDao.listarTodos()) {
					System.out.println(c);
				}
				break;
			case 4: // Agendamentos
				AgendamentoDAO ageDao = new AgendamentoDAO();

				for (Agendamento a : ageDao.listarTodos()) {
					System.out.println(a);
				}
				break;
			case 5: // Prontuário
				ConsultaDAO conDao = new ConsultaDAO();

				System.out.print("Informe o ID do prontuário: ");
				int idP = sc.nextInt();

				for (Consulta consulta : conDao.listarPorProntuario(idP)) {
					System.out.println(consulta);
				}
				break;
			case 6: // Receita
				ReceitaDAO recDao = new ReceitaDAO();

				System.out.print("Informe o ID da consulta: ");
				int idC = sc.nextInt();

				Receita receita = recDao.buscarPorConsulta(idC);

				if (receita != null) {
					System.out.println(receita);

					for (ItemReceita item : receita.getItens()) {
						System.out.println(item);
					}
				} else {
					System.out.println("Receita não encontrada.");
				}
				break;
			case 7: // Consultas do mês
				ConsultaDAO consultaDao = new ConsultaDAO();

				for (Consulta c : consultaDao.listarDoMes()) {
					System.out.println(c);
				}
				break;
			case 8: // Exames
				ExameDAO exameDao = new ExameDAO();

				System.out.print("Informe o ID da consulta: ");
				int idConsulta = sc.nextInt();

				for (Exame exame : exameDao.listarPorConsulta(idConsulta)) {
					System.out.println(exame);
				}
				break;
			case 0: // Sair
				System.out.println("Encerrando sistema...");
				break;
			default:
				System.out.println("Opção inválida.");
			}
		}
		sc.close();
	}
}