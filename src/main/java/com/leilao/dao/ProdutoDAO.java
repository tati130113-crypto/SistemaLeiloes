package com.leilao.dao;

import com.leilao.database.DatabaseConfig;
import com.leilao.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private Connection connection;
    
    public ProdutoDAO() {
        this.connection = DatabaseConfig.getConnection();
    }
    
    public boolean cadastrarProduto(Produto produto) {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, 'A VENDA')";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, produto.getNome());
            pstmt.setDouble(2, produto.getValor());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    produto.setId(rs.getInt(1));
                }
                System.out.println("✅ Produto cadastrado: " + produto.getNome());
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao cadastrar produto: " + e.getMessage());
        }
        return false;
    }
    
    public boolean venderProduto(int id) {
        String sql = "UPDATE produtos SET status = 'VENDIDO' WHERE id = ? AND status = 'A VENDA'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Produto ID " + id + " vendido com sucesso!");
                return true;
            } else {
                System.out.println("⚠️ Produto ID " + id + " não encontrado ou já vendido");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao vender produto: " + e.getMessage());
            return false;
        }
    }
    
    public List<Produto> listarProdutosVendidos() {
        List<Produto> produtosVendidos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE status = 'VENDIDO' ORDER BY id DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getDouble("valor"));
                p.setStatus(rs.getString("status"));
                produtosVendidos.add(p);
            }
            System.out.println("📊 Total de produtos vendidos: " + produtosVendidos.size());
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar produtos vendidos: " + e.getMessage());
        }
        return produtosVendidos;
    }
    
    public List<Produto> listarTodosProdutos() {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos ORDER BY id DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getDouble("valor"));
                p.setStatus(rs.getString("status"));
                produtos.add(p);
            }
            System.out.println("📊 Total de produtos no sistema: " + produtos.size());
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar produtos: " + e.getMessage());
        }
        return produtos;
    }
    
    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM produtos WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setValor(rs.getDouble("valor"));
                p.setStatus(rs.getString("status"));
                return p;
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar produto: " + e.getMessage());
        }
        return null;
    }
    
    public int contarProdutosPorStatus(String status) {
        String sql = "SELECT COUNT(*) FROM produtos WHERE status = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao contar produtos: " + e.getMessage());
        }
        return 0;
    }
    
    public double somarValorVendas() {
        String sql = "SELECT SUM(valor) FROM produtos WHERE status = 'VENDIDO'";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao somar vendas: " + e.getMessage());
        }
        return 0;
    }
}