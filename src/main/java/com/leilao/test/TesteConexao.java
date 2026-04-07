package com.leilao.test;

import com.leilao.database.DatabaseConfig;
import com.leilao.dao.ProdutoDAO;
import com.leilao.model.Produto;
import java.util.List;

public class TesteConexao {
    public static void main(String[] args) {
        System.out.println("=== Teste de Conexão com MySQL ===\n");
        
        // Testar conexão
        DatabaseConfig.getConnection();
        
        // Testar listagem
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> produtos = dao.listarTodosProdutos();
        
        System.out.println("\n📦 Produtos cadastrados:");
        System.out.println("ID | Nome | Valor | Status");
        System.out.println("----------------------------------------");
        
        for (Produto p : produtos) {
            System.out.printf("%d | %s | R$ %.2f | %s%n", 
                p.getId(), p.getNome(), p.getValor(), p.getStatus());
        }
        
        System.out.println("\n✅ Teste concluído com sucesso!");
    }
}