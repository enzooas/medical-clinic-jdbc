package dao;

import model.Profissional;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfissionalDAO {

	private static final String SQL_LIST = """
			SELECT p.*, e.nome AS especialidade
			FROM profissional p
			INNER JOIN especialidade e ON e.id = p.id_especialidade
			ORDER BY p.nome
			""";
	private static final String SQL_BY_ID = """
			SELECT p.*, e.nome AS especialidade
			FROM profissional p
			INNER JOIN especialidade e ON e.id = p.id_especialidade
			WHERE p.id = ?
			""";
	private static final String SQL_INSERT = """
			INSERT INTO profissional(id_endereco, id_especialidade, nome, cpf, conselho_num, conselho_tipo, telefone, email)
			VALUES (?, ?, ?, ?, ?, ?, ?, ?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE profissional
			SET id_endereco=?, id_especialidade=?, nome=?, cpf=?, conselho_num=?, conselho_tipo=?, telefone=?, email=?
			WHERE id = ?
			""";
	private static final String SQL_DELETE = "DELETE FROM profissional WHERE id = ?";

	public List<Profissional> listarTodos() throws SQLException {

		List<Profissional> lista = new ArrayList<>();

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_LIST);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				lista.add(mapRow(rs));
			}
		}
		return lista;
	}

	public Profissional buscarPorId(int id) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? mapRow(rs) : null;
			}
		}
	}

	public int inserir(Profissional p) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

			if (p.getIdEndereco() > 0) {
				ps.setInt(1, p.getIdEndereco());
			} else { 
				ps.setNull(1, Types.INTEGER);
			}
			ps.setInt(2, p.getIdEspecialidade());
			ps.setString(3, p.getNome());
			ps.setString(4, p.getCpf());
			ps.setString(5, p.getConselhoNum());
			ps.setString(6, p.getConselhoTipo());
			ps.setString(7, p.getTelefone());
			ps.setString(8, p.getEmail());

			ps.executeUpdate();

			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	public void atualizar(Profissional p) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

			if (p.getIdEndereco() > 0) {
				ps.setInt(1, p.getIdEndereco());
			} else {
				ps.setNull(1, Types.INTEGER);
			}
			ps.setInt(2, p.getIdEspecialidade());
			ps.setString(3, p.getNome());
			ps.setString(4, p.getCpf());
			ps.setString(5, p.getConselhoNum());
			ps.setString(6, p.getConselhoTipo());
			ps.setString(7, p.getTelefone());
			ps.setString(8, p.getEmail());
			ps.setInt(9, p.getId());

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

	private Profissional mapRow(ResultSet rs) throws SQLException {

		Profissional p = new Profissional();

		p.setId(rs.getInt("id"));
		p.setIdEspecialidade(rs.getInt("id_especialidade"));
		p.setIdEndereco(rs.getInt("id_endereco"));
		p.setNome(rs.getString("nome"));
		p.setCpf(rs.getString("cpf"));
		p.setConselhoNum(rs.getString("conselho_num"));
		p.setConselhoTipo(rs.getString("conselho_tipo"));
		p.setTelefone(rs.getString("telefone"));
		p.setEmail(rs.getString("email"));
		
		p.setNomeEspecialidade(rs.getString("especialidade"));
		
		return p;
	}
}