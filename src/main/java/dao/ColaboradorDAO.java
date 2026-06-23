package dao;

import model.Colaborador;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColaboradorDAO {

	private static final String SQL_LIST = "SELECT * FROM colaborador ORDER BY nome";
	private static final String SQL_BY_ID = "SELECT * FROM colaborador WHERE id = ?";
	private static final String SQL_INSERT = """
			INSERT INTO colaborador(id_endereco, nome, cpf, cargo, telefone, email)
			VALUES (?, ?, ?, ?, ?, ?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE colaborador
			SET id_endereco=?, nome=?, cpf=?, cargo=?, telefone=?, email=?
			WHERE id=?
			""";
	private static final String SQL_DELETE = "DELETE FROM colaborador WHERE id = ?";

	public List<Colaborador> listarTodos() throws SQLException {
		List<Colaborador> lista = new ArrayList<>();
		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_LIST);
			 ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				lista.add(mapRow(rs));
			}
		}
		return lista;
	}

	public Colaborador buscarPorId(int id) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRow(rs) : null;
			}
		}
	}

	public int inserir(Colaborador c) throws SQLException {
		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
			if (c.getIdEndereco() > 0) {
				ps.setInt(1, c.getIdEndereco());
			} else {
				ps.setNull(1, Types.INTEGER);
			}	
			ps.setString(2, c.getNome());
			ps.setString(3, c.getCpf());
			ps.setString(4, c.getCargo());
			ps.setString(5, c.getTelefone());
			ps.setString(6, c.getEmail());
			
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	public void atualizar(Colaborador c) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
			if (c.getIdEndereco() > 0) {
				ps.setInt(1, c.getIdEndereco());
			} else {
				ps.setNull(1, Types.INTEGER);
			}	
			ps.setString(2, c.getNome());
			ps.setString(3, c.getCpf());
			ps.setString(4, c.getCargo());
			ps.setString(5, c.getTelefone());
			ps.setString(6, c.getEmail());
			ps.setInt(7, c.getId());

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

	private Colaborador mapRow(ResultSet rs) throws SQLException {
		Colaborador c = new Colaborador();

		c.setId(rs.getInt("id"));
		c.setNome(rs.getString("nome"));
		c.setCpf(rs.getString("cpf"));
		c.setCargo(rs.getString("cargo"));
		c.setTelefone(rs.getString("telefone"));
		c.setEmail(rs.getString("email"));
		c.setIdEndereco(rs.getInt("id_endereco"));

		return c;
	}
}