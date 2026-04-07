package com.leilao.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class DatabaseConfig {
    private static final String URL = "jdbc:mysql://localhost:3306/leilao_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "M@ia2505";
    private static Connection connection;
    
    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Conectado ao MySQL com sucesso!");
                System.out.println("📊 Banco de dados: leilao_db");
                criarTabelaSeNaoExistir();
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("❌ Erro ao conectar ao MySQL: " + e.getMessage());
                System.err.println("⚠️ Verifique se o MySQL está rodando e as credenciais estão corretas!");
                e.printStackTrace();
            }
        }
        return connection;
    }
    
    private static void criarTabelaSeNaoExistir() {
        String sql = "CREATE TABLE IF NOT EXISTS produtos (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY, " +
                     "nome VARCHAR(100) NOT NULL, " +
                     "valor DECIMAL(10,2) NOT NULL, " +
                     "status VARCHAR(20) DEFAULT 'A VENDA', " +
                     "data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        try (Statement stmt = getConnection().createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Tabela produtos verificada com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro ao verificar tabela: " + e.getMessage());
        }
    }
    
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("✅ Conexão MySQL fechada!");
            } catch (SQLException e) {
                System.err.println("❌ Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }
}