package dao;

import model.Exame;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExameDAO {

    private static final String SQL_LIST_BY_CONSULTA = """
            SELECT e.*, te.nome AS tipo_exame
            FROM exame e
            INNER JOIN tipo_exame te ON te.id = e.id_tipo_exame
            WHERE e.id_consulta = ?
            ORDER BY e.id
            """;
    private static final String SQL_BY_ID = """
            SELECT e.*, te.nome AS tipo_exame
            FROM exame e
            INNER JOIN tipo_exame te ON te.id = e.id_tipo_exame
            WHERE e.id = ?
            """;
    private static final String SQL_INSERT = """
            INSERT INTO exame(id_tipo_exame, id_consulta, descricao, resultado, dt_resultado, status)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
    private static final String SQL_UPDATE = """
            UPDATE exame
            SET id_tipo_exame=?, id_consulta=?, descricao=?, resultado=?, dt_resultado=?, status=?
            WHERE id = ?
            """;
    private static final String SQL_DELETE = "DELETE FROM exame WHERE id = ?";

    public List<Exame> listarPorConsulta(int idConsulta) throws SQLException {
        List<Exame> lista = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_LIST_BY_CONSULTA)) {

            ps.setInt(1, idConsulta);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRow(rs));
                }
            }
        }
        return lista;
    }

    public Exame buscarPorId(int id) throws SQLException {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int inserir(Exame e) throws SQLException {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getIdTipoExame());
            ps.setInt(2, e.getIdConsulta());
            ps.setString(3, e.getDescricao());
            ps.setString(4, e.getResultado());
            if (e.getDtResultado() != null) {
                ps.setDate(5, Date.valueOf(e.getDtResultado()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            ps.setString(6, e.getStatus());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    public void atualizar(Exame e) throws SQLException {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            ps.setInt(1, e.getIdTipoExame());
            ps.setInt(2, e.getIdConsulta());
            ps.setString(3, e.getDescricao());
            ps.setString(4, e.getResultado());
            if (e.getDtResultado() != null) {
                ps.setDate(5, Date.valueOf(e.getDtResultado()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            ps.setString(6, e.getStatus());
            ps.setInt(7, e.getId());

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

    private Exame mapRow(ResultSet rs) throws SQLException {

        Exame e = new Exame();

        e.setId(rs.getInt("id"));
        e.setIdTipoExame(rs.getInt("id_tipo_exame"));
        e.setIdConsulta(rs.getInt("id_consulta"));
        e.setDescricao(rs.getString("descricao"));
        e.setResultado(rs.getString("resultado"));

        Date data = rs.getDate("dt_resultado");

        if (data != null) {
            e.setDtResultado(data.toLocalDate());
        }

        e.setStatus(rs.getString("status"));

        try {
            e.setNomeTipoExame(rs.getString("tipo_exame"));
        } catch (SQLException ignored) {
        }
        return e;
    }
}