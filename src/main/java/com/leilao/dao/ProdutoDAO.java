package com.leilao.dao;

import com.leilao.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


// Commit #1 e #2: Implementadas operacoes de venda e listagem de produtos vendidos
public class ProdutoDAO {
    private Connection connection;
    
    public ProdutoDAO() {
        try {
            Class.forName("org.h2.Driver");
            connection = DriverManager.getConnection("jdbc:h2:mem:leiloesdb;DB_CLOSE_DELAY=-1", "sa", "");
            criarTabela();
            System.out.println("Banco de dados conectado com sucesso!");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Erro ao conectar ao banco: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS produtos (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
                     "nome VARCHAR(100) NOT NULL, " +
                     "valor DECIMAL(10,2) NOT NULL, " +
                     "status VARCHAR(20) DEFAULT 'A VENDA')";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela criada com sucesso!");
            inserirProdutosExemplo();
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
    
    private void inserirProdutosExemplo() {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM produtos");
            rs.next();
            int count = rs.getInt(1);
            
            if (count == 0) {
                String insertSql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
                PreparedStatement pstmt = connection.prepareStatement(insertSql);
                
                pstmt.setString(1, "Notebook Dell");
                pstmt.setDouble(2, 2500.00);
                pstmt.setString(3, "A VENDA");
                pstmt.executeUpdate();
                
                pstmt.setString(1, "iPhone 13");
                pstmt.setDouble(2, 3500.00);
                pstmt.setString(3, "A VENDA");
                pstmt.executeUpdate();
                
                pstmt.setString(1, "Monitor Samsung");
                pstmt.setDouble(2, 800.00);
                pstmt.setString(3, "VENDIDO");
                pstmt.executeUpdate();
                
                System.out.println("Produtos exemplo inseridos!");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir exemplos: " + e.getMessage());
        }
    }
    
    public boolean cadastrarProduto(Produto produto) {
        if (connection == null) return false;
        
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, produto.getNome());
            pstmt.setDouble(2, produto.getValor());
            pstmt.setString(3, "A VENDA");
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    produto.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar: " + e.getMessage());
        }
        return false;
    }
    
    public boolean venderProduto(int id) {
        if (connection == null) return false;
        
        String sql = "UPDATE produtos SET status = 'VENDIDO' WHERE id = ? AND status = 'A VENDA'";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao vender: " + e.getMessage());
            return false;
        }
    }
    
    public List<Produto> listarProdutosVendidos() {
        List<Produto> produtosVendidos = new ArrayList<>();
        if (connection == null) return produtosVendidos;
        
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
        } catch (SQLException e) {
            System.err.println("Erro ao listar vendidos: " + e.getMessage());
        }
        return produtosVendidos;
    }
    
    public List<Produto> listarTodosProdutos() {
        List<Produto> produtos = new ArrayList<>();
        if (connection == null) return produtos;
        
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
        } catch (SQLException e) {
            System.err.println("Erro ao listar todos: " + e.getMessage());
        }
        return produtos;
    }
    
    public Produto buscarProdutoPorId(int id) {
        if (connection == null) return null;
        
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
            System.err.println("Erro ao buscar: " + e.getMessage());
        }
        return null;
    }
    
    public int contarProdutosPorStatus(String status) {
        if (connection == null) return 0;
        
        String sql = "SELECT COUNT(*) FROM produtos WHERE status = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar: " + e.getMessage());
        }
        return 0;
    }
}