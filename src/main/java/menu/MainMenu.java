package menu;

import java.util.Scanner;

import service.AgendamentoService;
import service.ColaboradorService;
import service.ConsultaService;
import service.EspecialidadeService;
import service.ExameService;
import service.MedicamentoService;
import service.PacienteService;
import service.ProfissionalService;
import service.ReceitaService;
import service.TipoExameService;

public class MainMenu extends MenuBase {

    private final PacienteMenu pacienteMenu;
    private final ProfissionalMenu profissionalMenu;
    private final ColaboradorMenu colaboradorMenu;
    private final AgendamentoMenu agendamentoMenu;
    private final ConsultaMenu consultaMenu;
    private final ReceitaMenu receitaMenu;
    private final ExameMenu exameMenu;
    private final EspecialidadeMenu especialidadeMenu;
    private final MedicamentoMenu medicamentoMenu;
    private final TipoExameMenu tipoExameMenu;

    public MainMenu(Scanner sc) {
        super(sc);
        pacienteMenu = new PacienteMenu(sc, new PacienteService());
        profissionalMenu = new ProfissionalMenu(sc, new ProfissionalService());
        colaboradorMenu = new ColaboradorMenu(sc, new ColaboradorService());
        agendamentoMenu = new AgendamentoMenu(sc, new AgendamentoService());
        consultaMenu = new ConsultaMenu(sc, new ConsultaService());
        receitaMenu = new ReceitaMenu(sc, new ReceitaService());
        exameMenu = new ExameMenu(sc, new ExameService());
        especialidadeMenu = new EspecialidadeMenu(sc, new EspecialidadeService());
        medicamentoMenu = new MedicamentoMenu(sc, new MedicamentoService());
        tipoExameMenu = new TipoExameMenu(sc, new TipoExameService());
    }

    @Override
    public void exibirMenu() {

        int option;

        do {
            printMenu(
                "Sistema Clínica Médica",
                "1 - Pacientes",
                "2 - Profissionais",
                "3 - Colaboradores",
                "4 - Agendamentos",
                "5 - Consultas",
                "6 - Receitas",
                "7 - Exames",
                "8 - Especialidades",
                "9 - Medicamentos",
                "10 - Tipos de Exame",
                "0 - Sair"
            );

            option = readInt("Escolha uma opção: ");

            switch (option) {

                case 1:
                    pacienteMenu.exibirMenu();
                    break;
                case 2:
                    profissionalMenu.exibirMenu();
                    break;
                case 3:
                    colaboradorMenu.exibirMenu();
                    break;
                case 4:
                    agendamentoMenu.exibirMenu();
                    break;
                case 5:
                    consultaMenu.exibirMenu();
                    break;
                case 6:
                    receitaMenu.exibirMenu();
                    break;
                case 7:
                    exameMenu.exibirMenu();
                    break;
                case 8:
                    especialidadeMenu.exibirMenu();
                    break;
                case 9:
                    medicamentoMenu.exibirMenu();
                    break;
                case 10:
                    tipoExameMenu.exibirMenu();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (option != 0);
    }
}
