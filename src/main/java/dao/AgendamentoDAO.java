package dao;

import model.Agendamento;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {

    private static final String SQL_LIST = """
	        SELECT a.*,
	               p.nome  AS paciente,
	               pr.nome AS profissional,
	               e.nome  AS especialidade,
	               c.nome  AS colaborador
	        FROM agendamento a
	        INNER JOIN paciente     p  ON p.id  = a.id_paciente
	        INNER JOIN profissional pr ON pr.id = a.id_profissional
	        INNER JOIN especialidade e ON e.id  = pr.id_especialidade
	        INNER JOIN colaborador   c ON c.id  = a.id_colaborador
	        ORDER BY a.data_hora DESC
	        """;
    private static final String SQL_BY_ID = "SELECT * FROM agendamento WHERE id = ?";
    private static final String SQL_INSERT = """
	        INSERT INTO agendamento(id_paciente, id_profissional, id_colaborador, data_hora, status, observacao)
	        VALUES (?, ?, ?, ?, ?, ?)
	        """;
    private static final String SQL_UPDATE = """
	        UPDATE agendamento
			SET id_paciente=?, id_profissional=?, id_colaborador=?, data_hora=?, status=?, observacao=?
			WHERE id = ?
	        """;
	private static final String SQL_DELETE = "DELETE FROM agendamento WHERE id = ?";
			
    public List<Agendamento> listarTodos() throws SQLException {
        List<Agendamento> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_LIST);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapRow(rs));
            }
        }
        return lista;
    }
    
    public Agendamento buscarPorId(int id) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRow(rs) : null;
			}
		}
	}

    public int inserir(Agendamento a) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdPaciente());
            ps.setInt(2, a.getIdProfissional());
            ps.setInt(3, a.getIdColaborador());
            ps.setTimestamp(4, Timestamp.valueOf(a.getDataHora()));
            ps.setString(5, a.getStatus() == null ? "AGENDADO" : a.getStatus());
            ps.setString(6, a.getObservacao());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    public void atualizar(Agendamento a) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
        	 ps.setInt(1, a.getIdPaciente());
             ps.setInt(2, a.getIdProfissional());
             ps.setInt(3, a.getIdColaborador());
             ps.setTimestamp(4, Timestamp.valueOf(a.getDataHora()));
             ps.setString(5, a.getStatus() == null ? "AGENDADO" : a.getStatus());
             ps.setString(6, a.getObservacao());
             ps.setInt(7, a.getId());
            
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

    private Agendamento mapRow(ResultSet rs) throws SQLException {
        Agendamento a = new Agendamento();
        
        a.setId(rs.getInt("id"));
        a.setIdPaciente(rs.getInt("id_paciente"));
        a.setIdProfissional(rs.getInt("id_profissional"));
        a.setIdColaborador(rs.getInt("id_colaborador"));
        a.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
        a.setStatus(rs.getString("status"));
        a.setObservacao(rs.getString("observacao"));
        
        a.setNomePaciente(rs.getString("paciente"));
        a.setNomeProfissional(rs.getString("profissional"));
        a.setNomeEspecialidade(rs.getString("especialidade"));
        a.setNomeColaborador(rs.getString("colaborador"));
        
        return a;
    }
}