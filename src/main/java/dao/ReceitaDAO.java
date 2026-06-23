package dao;

import model.Receita;
import model.ItemReceita;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceitaDAO {

	private static final String SQL_LIST_ALL = """
			SELECT r.*,
			       p.nome  AS paciente,
			       pr.nome AS profissional
			FROM receita r
			INNER JOIN consulta c      ON c.id = r.id_consulta
			INNER JOIN agendamento a   ON a.id = c.id_agendamento
			INNER JOIN paciente p      ON p.id = a.id_paciente
			INNER JOIN profissional pr ON pr.id = a.id_profissional
			ORDER BY r.dt_emissao DESC
			""";
	private static final String SQL_BY_ID = """
			SELECT r.*,
			       p.nome  AS paciente,
			       pr.nome AS profissional
			FROM receita r
			INNER JOIN consulta c      ON c.id = r.id_consulta
			INNER JOIN agendamento a   ON a.id = c.id_agendamento
			INNER JOIN paciente p      ON p.id = a.id_paciente
			INNER JOIN profissional pr ON pr.id = a.id_profissional
			WHERE r.id = ?
			""";
	private static final String SQL_BY_CONSULTA = """
			SELECT r.*,
			       p.nome  AS paciente,
			       pr.nome AS profissional
			FROM receita r
			INNER JOIN consulta c      ON c.id = r.id_consulta
			INNER JOIN agendamento a   ON a.id = c.id_agendamento
			INNER JOIN paciente p      ON p.id = a.id_paciente
			INNER JOIN profissional pr ON pr.id = a.id_profissional
			WHERE r.id_consulta = ?
			""";
	private static final String SQL_ITENS = """
			SELECT ir.*,
			       m.nome AS nome_medicamento,
			       m.concentracao,
			       m.forma_farm
			FROM item_receita ir
			INNER JOIN medicamento m ON m.id = ir.id_medicamento
			WHERE ir.id_receita = ?
			""";
	private static final String SQL_INSERT = """
			INSERT INTO receita(id_consulta, dt_emissao, validade, observacoes)
			VALUES (?, ?, ?, ?)
			""";
	private static final String SQL_UPDATE = """
			UPDATE receita
			SET id_consulta=?, dt_emissao=?, validade=?, observacoes=?
			WHERE id = ?
			""";
	private static final String SQL_DELETE = "DELETE FROM receita WHERE id = ?";

	public List<Receita> listarTodos() throws SQLException {

		List<Receita> lista = new ArrayList<>();

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_LIST_ALL);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				Receita receita = mapRow(rs);
				receita.setItens(listarItens(conn, receita.getId()));

				lista.add(receita);
			}
		}
		return lista;
	}

	public Receita buscarPorId(int id) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
				PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				Receita receita = mapRow(rs);
				receita.setItens(listarItens(conn, receita.getId()));

				return receita;
			}
		}
	}

	public Receita buscarPorConsulta(int idConsulta) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_BY_CONSULTA)) {
			ps.setInt(1, idConsulta);

			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return null;
				}
				Receita receita = mapRow(rs);
				receita.setItens(listarItens(conn, receita.getId()));

				return receita;
			}
		}
	}

	public int inserir(Receita r) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

			ps.setInt(1, r.getIdConsulta());
			ps.setDate(2, Date.valueOf(r.getDtEmissao()));
			ps.setInt(3, r.getValidade());
			ps.setString(4, r.getObservacoes());

			ps.executeUpdate();

			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	public void atualizar(Receita r) throws SQLException {

		try (Connection conn = ConnectionFactory.getConnection();
			 PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

			ps.setInt(1, r.getIdConsulta());
			ps.setDate(2, Date.valueOf(r.getDtEmissao()));
			ps.setInt(3, r.getValidade());
			ps.setString(4, r.getObservacoes());
			ps.setInt(5, r.getId());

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

	private List<ItemReceita> listarItens(Connection conn, int idReceita) throws SQLException {

		List<ItemReceita> itens = new ArrayList<>();

		try (PreparedStatement ps = conn.prepareStatement(SQL_ITENS)) {
			ps.setInt(1, idReceita);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					itens.add(mapItemRow(rs));
				}
			}
		}
		return itens;
	}

	private Receita mapRow(ResultSet rs) throws SQLException {

		Receita r = new Receita();

		r.setId(rs.getInt("id"));
		r.setIdConsulta(rs.getInt("id_consulta"));
		r.setDtEmissao(rs.getDate("dt_emissao").toLocalDate());
		r.setValidade(rs.getInt("validade"));
		r.setObservacoes(rs.getString("observacoes"));

		r.setNomePaciente(rs.getString("paciente"));
		r.setNomeProfissional(rs.getString("profissional"));

		return r;
	}

	private ItemReceita mapItemRow(ResultSet rs) throws SQLException {

		ItemReceita ir = new ItemReceita();

		ir.setId(rs.getInt("id"));
		ir.setIdReceita(rs.getInt("id_receita"));
		ir.setIdMedicamento(rs.getInt("id_medicamento"));
		ir.setPosologia(rs.getString("posologia"));
		ir.setQuantidade(rs.getInt("quantidade"));

		ir.setNomeMedicamento(rs.getString("nome_medicamento"));
		ir.setConcentracao(rs.getString("concentracao"));
		ir.setFormaFarm(rs.getString("forma_farm"));

		return ir;
	}
}