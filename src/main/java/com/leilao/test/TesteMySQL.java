package com.leilao.test;

import com.leilao.database.DatabaseConfig;
import com.leilao.dao.ProdutoDAO;
import com.leilao.model.Produto;
import java.util.List;

public class TesteMySQL {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE CONEXÃO COM MYSQL ===\n");
        
        // Testar conexão
        DatabaseConfig.getConnection();
        
        // Testar listagem
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> produtos = dao.listarTodosProdutos();
        
        System.out.println("\n📦 PRODUTOS CADASTRADOS:");
        System.out.println("┌────┬────────────────────────────┬──────────┬──────────┐");
        System.out.println("│ ID │ NOME                       │ VALOR    │ STATUS   │");
        System.out.println("├────┼────────────────────────────┼──────────┼──────────┤");
        
        for (Produto p : produtos) {
            System.out.printf("│ %2d │ %-26s │ R$ %6.2f │ %-8s │%n", 
                p.getId(), 
                p.getNome().length() > 26 ? p.getNome().substring(0, 23) + "..." : p.getNome(),
                p.getValor(), 
                p.getStatus());
        }
        System.out.println("└────┴────────────────────────────┴──────────┴──────────┘");
        
        // Estatísticas
        int aVenda = dao.contarProdutosPorStatus("A VENDA");
        int vendidos = dao.contarProdutosPorStatus("VENDIDO");
        double totalVendas = dao.somarValorVendas();
        
        System.out.println("\n📊 ESTATÍSTICAS:");
        System.out.println("   • Produtos à venda: " + aVenda);
        System.out.println("   • Produtos vendidos: " + vendidos);
        System.out.println("   • Total de produtos: " + (aVenda + vendidos));
        System.out.println("   • Valor total vendido: R$ " + String.format("%.2f", totalVendas));
        
        System.out.println("\n✅ Teste concluído com sucesso!");
    }
}