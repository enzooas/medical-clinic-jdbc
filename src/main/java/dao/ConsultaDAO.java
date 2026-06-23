package dao;

import model.Consulta;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    private static final String SQL_BY_MONTH = """
	        SELECT con.*, pat.nome AS paciente
			FROM consulta con
			INNER JOIN agendamento ag ON ag.id = con.id_agendamento
			INNER JOIN paciente pat ON pat.id = ag.id_paciente
			WHERE EXTRACT(MONTH FROM con.dt_consulta) = ?
			  AND EXTRACT(YEAR  FROM con.dt_consulta) = ?
			ORDER BY con.dt_consulta
			""";
    private static final String SQL_PRONTUARIO = """
	        SELECT con.*, pat.nome AS paciente
	        FROM consulta con
	        INNER JOIN agendamento ag ON ag.id   = con.id_agendamento
	        INNER JOIN paciente    pat ON pat.id = ag.id_paciente
	        WHERE con.id_prontuario = ?
	        ORDER BY con.dt_consulta
	        """;
    private static final String SQL_BY_ID = """
    		SELECT con.*, pat.nome AS paciente
    		FROM consulta con
    		INNER JOIN agendamento ag ON ag.id = con.id_agendamento
    		INNER JOIN paciente pat ON pat.id = ag.id_paciente
    		WHERE con.id = ?
    		""";
    private static final String SQL_INSERT = """
	        INSERT INTO consulta(id_agendamento, id_prontuario, dt_consulta, anamnese, diagnostico, tratamento, observacoes)
	        VALUES (?, ?, ?, ?, ?, ?, ?)
	        """;
    private static final String SQL_UPDATE = """
			UPDATE consulta
			SET id_agendamento=?, id_prontuario=?, dt_consulta=?, anamnese=?, diagnostico=?, tratamento=?, observacoes=?
			WHERE id = ?
			""";
    private static final String SQL_DELETE = "DELETE FROM consulta WHERE id = ?";

    public List<Consulta> listarPorMes(int mes, int ano) throws SQLException {
        List<Consulta> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BY_MONTH)) {

            ps.setInt(1, mes);
            ps.setInt(2, ano);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRowSimples(rs));
                }
            }
        }
        return lista;
    }

    public List<Consulta> listarPorProntuario(int idProntuario) throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_PRONTUARIO)) {
            ps.setInt(1, idProntuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapRowCompleto(rs));
            }
        }
        return lista;
    }

    public Consulta buscarPorId(int id) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRowCompleto(rs) : null;
			}
		}
	}
    
    public int inserir(Consulta c) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getIdAgendamento());
            ps.setInt(2, c.getIdProntuario());
            ps.setTimestamp(3, Timestamp.valueOf(c.getDtConsulta()));
            ps.setString(4, c.getAnamnese());
            ps.setString(5, c.getDiagnostico());
            ps.setString(6, c.getTratamento());
            ps.setString(7, c.getObservacoes());
            
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }
    
    public void atualizar(Consulta c) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
        	ps.setInt(1, c.getIdAgendamento());
            ps.setInt(2, c.getIdProntuario());
            ps.setTimestamp(3, Timestamp.valueOf(c.getDtConsulta()));
            ps.setString(4, c.getAnamnese());
            ps.setString(5, c.getDiagnostico());
            ps.setString(6, c.getTratamento());
            ps.setString(7, c.getObservacoes());
            ps.setInt(8, c.getId());
            
            ps.executeUpdate();
        }
    }
    
    public void excluir(int id) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Consulta mapRowSimples(ResultSet rs) throws SQLException {
        Consulta c = new Consulta();

        c.setId(rs.getInt("id"));
        c.setDtConsulta(rs.getTimestamp("dt_consulta").toLocalDateTime());
        c.setDiagnostico(rs.getString("diagnostico"));
        c.setNomePaciente(rs.getString("paciente"));

        return c;
    }

    private Consulta mapRowCompleto(ResultSet rs) throws SQLException {
        Consulta c = mapRowSimples(rs);
        c.setAnamnese(rs.getString("anamnese"));
        c.setTratamento(rs.getString("tratamento"));
        c.setObservacoes(rs.getString("observacoes"));
        return c;
    }
}