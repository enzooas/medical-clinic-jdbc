package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connection.ConnectionFactory;
import model.TipoExame;

public class TipoExameDAO {

	private static final String SQL_LIST = "SELECT * FROM tipo_exame ORDER BY nome";
    private static final String SQL_BY_ID = "SELECT * FROM tipo_exame WHERE id = ?";
    private static final String SQL_INSERT = """
            INSERT INTO tipo_exame(nome, descricao)
            VALUES (?, ?)
            """;
    private static final String SQL_UPDATE = """
            UPDATE tipo_exame
            SET nome=?, descricao=?
            WHERE id = ?
            """;
    private static final String SQL_DELETE = "DELETE FROM tipo_exame WHERE id = ?";

    public List<TipoExame> listarTodos() throws SQLException {
        List<TipoExame> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_LIST);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
            	lista.add(mapRow(rs));
            }
        }
        return lista;
    }
    
    public TipoExame buscarPorId(int id) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int inserir(TipoExame te) throws SQLException {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, te.getNome());
            ps.setString(2, te.getDescricao());
            
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    public void atualizar(TipoExame te) throws SQLException {

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
        	ps.setString(1, te.getNome());
            ps.setString(2, te.getDescricao());
            ps.setInt(3, te.getId());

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

    private TipoExame mapRow(ResultSet rs) throws SQLException {

        TipoExame te = new TipoExame();

        te.setId(rs.getInt("id"));
        te.setNome(rs.getString("nome"));
        te.setDescricao(rs.getString("descricao"));

        return te;
    }
}