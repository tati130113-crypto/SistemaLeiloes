package com.leilao.view;

import com.leilao.dao.ProdutoDAO;
import com.leilao.model.Produto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaVendas extends JFrame {
    private JTable tabelaVendas;
    private DefaultTableModel modeloTabela;
    private JButton btnFechar;
    private JButton btnAtualizar;
    private ProdutoDAO produtoDAO;
    
    public TelaVendas(ProdutoDAO produtoDAO) {
        this.produtoDAO = produtoDAO;
        initComponents();
        setTitle("Produtos Vendidos");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        carregarVendas();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Painel superior
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(138, 43, 226));
        JLabel lblTitulo = new JLabel("PRODUTOS VENDIDOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panelTitulo.add(lblTitulo);
        add(panelTitulo, BorderLayout.NORTH);
        
        // Tabela de vendas
        String[] colunas = {"ID", "NOME DO PRODUTO", "VALOR (R$)", "STATUS"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabelaVendas = new JTable(modeloTabela);
        tabelaVendas.setRowHeight(25);
        tabelaVendas.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelaVendas.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabelaVendas.getTableHeader().setBackground(new Color(138, 43, 226));
        tabelaVendas.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(tabelaVendas);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);
        
        // Painel de botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnAtualizar = new JButton("ATUALIZAR");
        btnAtualizar.setBackground(new Color(30, 144, 255));
        btnAtualizar.setForeground(Color.BLACK);
        btnAtualizar.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtualizar.setPreferredSize(new Dimension(100, 28));
        btnAtualizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnFechar = new JButton("FECHAR");
        btnFechar.setBackground(new Color(169, 169, 169));
        btnFechar.setForeground(Color.BLACK);
        btnFechar.setFont(new Font("Arial", Font.BOLD, 11));
        btnFechar.setPreferredSize(new Dimension(80, 28));
        btnFechar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnFechar);
        
        add(panelBotoes, BorderLayout.SOUTH);
        
        // Eventos
        btnAtualizar.addActionListener(e -> carregarVendas());
        btnFechar.addActionListener(e -> dispose());
    }
    
    private void carregarVendas() {
        modeloTabela.setRowCount(0);
        List<Produto> vendidos = produtoDAO.listarProdutosVendidos();
        
        if (vendidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum produto vendido ainda!", "Informação", JOptionPane.INFORMATION_MESSAGE);
        }
        
        for (Produto p : vendidos) {
            modeloTabela.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                String.format("R$ %.2f", p.getValor()),
                "VENDIDO"
            });
        }
    }
}