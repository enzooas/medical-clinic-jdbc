package service;

import java.sql.SQLException;

import dao.ReceitaDAO;
import model.Receita;

public class ReceitaService {

    private final ReceitaDAO receitaDAO;

    public ReceitaService() {
        this.receitaDAO = new ReceitaDAO();
    }

    public Receita buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        return receitaDAO.buscarPorId(id);
    }
    
    public Receita buscarPorConsulta(int idConsulta) throws SQLException {
        if (idConsulta <= 0) {
            throw new IllegalArgumentException("ID da consulta inválido.");
        }
        return receitaDAO.buscarPorConsulta(idConsulta);
    }

    public int cadastrar(Receita receita) throws SQLException {
        validarReceita(receita);
        return receitaDAO.inserir(receita);
    }

    public void atualizar(Receita receita) throws SQLException {
        if (receita.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        validarReceita(receita);
        receitaDAO.atualizar(receita);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        receitaDAO.excluir(id);
    }

    private void validarReceita(Receita receita) {
       
    	if (receita == null) {
            throw new IllegalArgumentException("Receita não pode ser nula.");
        }
        
        if (receita.getIdConsulta() <= 0) {
        	throw new IllegalArgumentException("Consulta obrigatória.");
        }
        
        if (receita.getDtEmissao() == null) {
        	throw new IllegalArgumentException("Data de emissão obrigatória.");
        }
        
        if (receita.getValidade() <= 0) {
        	throw new IllegalArgumentException("Validade inválida.");
        }
    }
}