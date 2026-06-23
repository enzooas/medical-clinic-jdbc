package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionFactory;
import model.Medicamento;

public class MedicamentoDAO {

	private static final String SQL_LIST = "SELECT * FROM medicamento ORDER BY nome";
	private static final String SQL_BY_ID = "SELECT * FROM medicamento WHERE id = ?";
	private static final String SQL_INSERT = """
			INSERT INTO medicamento(nome, principioAtivo, concentracao, formaFarm)
			VALUES (?, ?, ?, ?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE medicamento
			SET nome=?, principioAtivo=?, concentracao=?, formaFarm=?
			WHERE id=?
			""";
	private static final String SQL_DELETE = "DELETE FROM medicamento WHERE id = ?";

	public List<Medicamento> listarTodos() throws SQLException {
		List<Medicamento> lista = new ArrayList<>();
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_LIST);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				lista.add(mapRow(rs));
		}
		return lista;
	}

	public Medicamento buscarPorId(int id) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRow(rs) : null;
			}
		}
	}

	public int inserir(Medicamento m) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, m.getNome());
			ps.setString(2, m.getPrincipioAtivo());
			ps.setString(3, m.getConcentracao());
			ps.setString(4, m.getFormaFarm());
			
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	public void atualizar(Medicamento m) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
			ps.setString(1, m.getNome());
			ps.setString(2, m.getPrincipioAtivo());
			ps.setString(3, m.getConcentracao());
			ps.setString(4, m.getFormaFarm());
			ps.setInt(5, m.getId());
			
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

	private Medicamento mapRow(ResultSet rs) throws SQLException {
		Medicamento m = new Medicamento();
		
		m.setId(rs.getInt("id"));
		m.setNome(rs.getString("nome"));
		m.setPrincipioAtivo(rs.getString("principio_ativo"));
		m.setConcentracao(rs.getString("concentracao"));
		m.setFormaFarm(rs.getString("forma_farm"));
		
		return m;
	}
}
