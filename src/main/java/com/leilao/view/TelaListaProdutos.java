package com.leilao.view;
// Commit #3 e #4: Implementada venda de produtos e navegacao para consulta de vendas
import com.leilao.dao.ProdutoDAO;
import com.leilao.model.Produto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class TelaListaProdutos extends JFrame {
    private JTable tabelaProdutos;
    private DefaultTableModel modeloTabela;
    private JTextField txtVenderId;
    private JButton btnVender;
    private JButton btnConsultarVendas;
    private JButton btnVoltar;
    private JButton btnAtualizar;
    private ProdutoDAO produtoDAO;
    private TelaInicial telaInicial;
    
    public TelaListaProdutos(ProdutoDAO produtoDAO, TelaInicial telaInicial) {
        this.produtoDAO = produtoDAO;
        this.telaInicial = telaInicial;
        initComponents();
        setTitle("Lista de Produtos - Sistema de Leilões");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        carregarTabela();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        // Painel superior
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(0, 51, 102));
        
        JLabel lblTitulo = new JLabel("LISTA DE PRODUTOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panelSuperior.add(lblTitulo);
        
        add(panelSuperior, BorderLayout.NORTH);
        
        // Tabela de produtos
        String[] colunas = {"ID", "NOME DO PRODUTO", "VALOR (R$)", "STATUS"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabelaProdutos = new JTable(modeloTabela);
        tabelaProdutos.setRowHeight(25);
        tabelaProdutos.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelaProdutos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tabelaProdutos.getTableHeader().setBackground(new Color(70, 130, 180));
        tabelaProdutos.getTableHeader().setForeground(Color.WHITE);
        
        // Renderizador para cores dos status
        tabelaProdutos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (column == 3) {
                    String status = (String) value;
                    if ("VENDIDO".equals(status)) {
                        c.setBackground(new Color(255, 200, 200));
                        c.setForeground(Color.RED);
                        setText("VENDIDO");
                    } else if ("A VENDA".equals(status)) {
                        c.setBackground(new Color(200, 255, 200));
                        c.setForeground(new Color(0, 100, 0));
                        setText("A VENDA");
                    }
                }
                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                }
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tabelaProdutos);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);
        
        // Painel inferior
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        
        // Painel de venda
        JPanel panelVenda = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelVenda.setBorder(BorderFactory.createTitledBorder("VENDER PRODUTO"));
        
        JLabel lblId = new JLabel("ID:");
        lblId.setFont(new Font("Arial", Font.BOLD, 12));
        panelVenda.add(lblId);
        
        txtVenderId = new JTextField(8);
        txtVenderId.setFont(new Font("Arial", Font.PLAIN, 12));
        txtVenderId.setHorizontalAlignment(JTextField.CENTER);
        panelVenda.add(txtVenderId);
        
        btnVender = new JButton("VENDER");
        btnVender.setBackground(new Color(255, 69, 0));
        btnVender.setForeground(Color.BLACK);
        btnVender.setFont(new Font("Arial", Font.BOLD, 11));
        btnVender.setPreferredSize(new Dimension(80, 28));
        btnVender.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelVenda.add(btnVender);
        
        panelInferior.add(panelVenda, BorderLayout.NORTH);
        
        // Painel de botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        btnAtualizar = new JButton("ATUALIZAR");
        btnAtualizar.setBackground(new Color(30, 144, 255));
        btnAtualizar.setForeground(Color.BLACK);
        btnAtualizar.setFont(new Font("Arial", Font.BOLD, 11));
        btnAtualizar.setPreferredSize(new Dimension(100, 28));
        btnAtualizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnConsultarVendas = new JButton("CONSULTAR VENDAS");
        btnConsultarVendas.setBackground(new Color(147, 112, 219));
        btnConsultarVendas.setForeground(Color.BLACK);
        btnConsultarVendas.setFont(new Font("Arial", Font.BOLD, 11));
        btnConsultarVendas.setPreferredSize(new Dimension(130, 28));
        btnConsultarVendas.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnVoltar = new JButton("VOLTAR");
        btnVoltar.setBackground(new Color(169, 169, 169));
        btnVoltar.setForeground(Color.BLACK);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 11));
        btnVoltar.setPreferredSize(new Dimension(80, 28));
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnConsultarVendas);
        panelBotoes.add(btnVoltar);
        
        panelInferior.add(panelBotoes, BorderLayout.SOUTH);
        
        add(panelInferior, BorderLayout.SOUTH);
        
        // Eventos
        btnVender.addActionListener(e -> venderProduto());
        btnConsultarVendas.addActionListener(e -> abrirTelaVendas());
        btnVoltar.addActionListener(e -> voltar());
        btnAtualizar.addActionListener(e -> carregarTabela());
    }
    
    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Produto> produtos = produtoDAO.listarTodosProdutos();
        
        for (Produto p : produtos) {
            modeloTabela.addRow(new Object[]{
                p.getId(),
                p.getNome(),
                String.format("R$ %.2f", p.getValor()),
                p.getStatus()
            });
        }
    }
    
    private void venderProduto() {
        String idStr = txtVenderId.getText().trim();
        
        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o ID do produto!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int id = Integer.parseInt(idStr);
            Produto produto = produtoDAO.buscarProdutoPorId(id);
            
            if (produto == null) {
                JOptionPane.showMessageDialog(this, "Produto não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
                txtVenderId.setText("");
                return;
            }
            
            if (produto.getStatus().equals("VENDIDO")) {
                JOptionPane.showMessageDialog(this, "Produto já foi vendido!", "Aviso", JOptionPane.WARNING_MESSAGE);
                txtVenderId.setText("");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this,
                "Vender produto: " + produto.getNome() + "?\nValor: R$ " + String.format("%.2f", produto.getValor()),
                "Confirmar Venda",
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (produtoDAO.venderProduto(id)) {
                    JOptionPane.showMessageDialog(this, "Venda realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                    txtVenderId.setText("");
                }
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido!", "Erro", JOptionPane.ERROR_MESSAGE);
            txtVenderId.setText("");
        }
    }
    
    private void abrirTelaVendas() {
        TelaVendas telaVendas = new TelaVendas(produtoDAO);
        telaVendas.setVisible(true);
    }
    
    private void voltar() {
        this.dispose();
        telaInicial.setVisible(true);
    }
}