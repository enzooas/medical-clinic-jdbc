package dao;

import model.Paciente;
import connection.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    private static final String SQL_LIST = "SELECT * FROM paciente ORDER BY nome";
    private static final String SQL_BY_ID = "SELECT * FROM paciente WHERE id = ?";
    private static final String SQL_INSERT = """
    		INSERT INTO paciente(id_endereco, nome, cpf, data_nasc, sexo, telefone, email)
    		VALUES (?, ?, ?, ?, ?, ?, ?)
    		""";
    private static final String SQL_UPDATE = """
    		UPDATE paciente
    		SET id_endereco=?, nome=?, cpf=?, data_nasc=?, sexo=?, telefone=?, email=?
    		WHERE id = ?
    		""";
    private static final String SQL_DELETE = "DELETE FROM paciente WHERE id = ?";

    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_LIST);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
            	lista.add(mapRow(rs));
            }
        }
        return lista;
    }

    public Paciente buscarPorId(int id) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public int inserir(Paciente p) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
        	if (p.getIdEndereco() > 0) {
            	ps.setInt(1, p.getIdEndereco());
            } else {
            	ps.setNull(1, Types.INTEGER);
            }
        	ps.setString(2, p.getNome());
            ps.setString(3, p.getCpf());
            ps.setDate(4, Date.valueOf(p.getDataNasc()));
            ps.setString(5, String.valueOf(p.getSexo()));
            ps.setString(6, p.getTelefone());
            ps.setString(7, p.getEmail());
            
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    public void atualizar(Paciente p) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
        	if (p.getIdEndereco() > 0) {
                ps.setInt(1, p.getIdEndereco());
            } else {
                ps.setNull(1, Types.INTEGER);
            }
        	ps.setString(2, p.getNome());
            ps.setString(3, p.getCpf());
            ps.setDate(4, Date.valueOf(p.getDataNasc()));
            ps.setString(5, String.valueOf(p.getSexo()));
            ps.setString(6, p.getTelefone());
            ps.setString(7, p.getEmail());
            ps.setInt(8, p.getId());
            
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

    private Paciente mapRow(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();
        
        p.setId(rs.getInt("id"));
        p.setIdEndereco(rs.getInt("id_endereco"));
        p.setNome(rs.getString("nome"));
        p.setCpf(rs.getString("cpf"));
        p.setDataNasc(rs.getDate("data_nasc").toLocalDate());
        p.setSexo(rs.getString("sexo").charAt(0));
        p.setTelefone(rs.getString("telefone"));
        p.setEmail(rs.getString("email"));
        
        return p;
    }
}