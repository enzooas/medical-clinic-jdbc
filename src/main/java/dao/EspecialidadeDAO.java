package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionFactory;
import model.Especialidade;

public class EspecialidadeDAO {

	private static final String SQL_LIST = "SELECT * FROM especialidade ORDER BY nome";
	private static final String SQL_BY_ID = "SELECT * FROM especialidade WHERE id = ?";
	private static final String SQL_INSERT = """
			INSERT INTO especialidade(nome)
			VALUES (?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE especialidade
			SET nome=?
			WHERE id=?
			""";
	private static final String SQL_DELETE = "DELETE FROM especialidade WHERE id = ?";

	public List<Especialidade> listarTodos() throws SQLException {
		List<Especialidade> lista = new ArrayList<>();
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_LIST);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				lista.add(mapRow(rs));
		}
		return lista;
	}

	public Especialidade buscarPorId(int id) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRow(rs) : null;
			}
		}
	}

	public int inserir(Especialidade e) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, e.getNome());
			
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	public void atualizar(Especialidade e) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
			ps.setString(1, e.getNome());
			ps.setInt(2, e.getId());
			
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

	private Especialidade mapRow(ResultSet rs) throws SQLException {
		Especialidade e = new Especialidade();
		
		e.setId(rs.getInt("id"));
		e.setNome(rs.getString("nome"));
		
		return e;
	}
}
