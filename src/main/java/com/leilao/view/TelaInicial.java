package com.leilao.view;

import com.leilao.dao.ProdutoDAO;
import com.leilao.model.Produto;
import javax.swing.*;
import java.awt.*;

public class TelaInicial extends JFrame {
    private JTextField txtNome;
    private JTextField txtValor;
    private JButton btnCadastrar;
    private JButton btnConsultar;
    private ProdutoDAO produtoDAO;
    
    public TelaInicial() {
        try {
            produtoDAO = new ProdutoDAO();
            initComponents();
            setTitle("Sistema de Leilões");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(500, 350);
            setLocationRelativeTo(null);
            setResizable(false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Erro ao inicializar o sistema: " + e.getMessage(),
                "Erro",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        JLabel lblTitulo = new JLabel("CADASTRE UM NOVO PRODUTO");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(0, 51, 102));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(lblTitulo, gbc);
        
        // Campo Nome
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(lblNome, gbc);
        
        txtNome = new JTextField(20);
        txtNome.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        mainPanel.add(txtNome, gbc);
        
        // Campo Valor
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel lblValor = new JLabel("Valor (R$):");
        lblValor.setFont(new Font("Arial", Font.BOLD, 12));
        mainPanel.add(lblValor, gbc);
        
        txtValor = new JTextField(20);
        txtValor.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridx = 1;
        mainPanel.add(txtValor, gbc);
        
        // Botão Cadastrar
        btnCadastrar = new JButton("CADASTRAR");
        btnCadastrar.setBackground(new Color(0, 102, 204));
        btnCadastrar.setForeground(Color.BLACK);
        btnCadastrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnCadastrar.setPreferredSize(new Dimension(150, 35));
        btnCadastrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(btnCadastrar, gbc);
        
        // Botão Consultar
        btnConsultar = new JButton("CONSULTAR PRODUTOS");
        btnConsultar.setBackground(new Color(46, 139, 87));
        btnConsultar.setForeground(Color.BLACK);
        btnConsultar.setFont(new Font("Arial", Font.BOLD, 12));
        btnConsultar.setPreferredSize(new Dimension(150, 35));
        btnConsultar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridy = 4;
        mainPanel.add(btnConsultar, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Eventos
        btnCadastrar.addActionListener(e -> cadastrarProduto());
        btnConsultar.addActionListener(e -> abrirListaProdutos());
    }
    
    private void cadastrarProduto() {
        String nome = txtNome.getText().trim();
        String valorStr = txtValor.getText().trim();
        
        if (nome.isEmpty() || valorStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            double valor = Double.parseDouble(valorStr);
            
            if (valor <= 0) {
                JOptionPane.showMessageDialog(this, "Valor deve ser maior que zero!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Produto produto = new Produto();
            produto.setNome(nome);
            produto.setValor(valor);
            
            if (produtoDAO.cadastrarProduto(produto)) {
                JOptionPane.showMessageDialog(this, "✅ PRODUTO CADASTRADO COM SUCESSO!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                txtNome.setText("");
                txtValor.setText("");
                txtNome.requestFocus();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar produto!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido! Use formato: 99.90", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void abrirListaProdutos() {
        TelaListaProdutos telaLista = new TelaListaProdutos(produtoDAO, this);
        telaLista.setVisible(true);
        this.setVisible(false);
    }
}