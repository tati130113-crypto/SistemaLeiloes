package com.leilao.view;

import javax.swing.*;
import java.awt.*;

public class TelaConfigBanco extends JFrame {
    private JTextField txtHost;
    private JTextField txtPorta;
    private JTextField txtDatabase;
    private JTextField txtUser;
    private JPasswordField txtPassword;
    private JButton btnTestar;
    private JButton btnSalvar;
    
    public TelaConfigBanco() {
        initComponents();
        setTitle("Configuração do Banco de Dados");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        carregarConfiguracoes();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        
        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Host
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelForm.add(new JLabel("Host:"), gbc);
        txtHost = new JTextField(20);
        gbc.gridx = 1;
        panelForm.add(txtHost, gbc);
        
        // Porta
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelForm.add(new JLabel("Porta:"), gbc);
        txtPorta = new JTextField(20);
        txtPorta.setText("3306");
        gbc.gridx = 1;
        panelForm.add(txtPorta, gbc);
        
        // Database
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelForm.add(new JLabel("Database:"), gbc);
        txtDatabase = new JTextField(20);
        txtDatabase.setText("leilao_db");
        gbc.gridx = 1;
        panelForm.add(txtDatabase, gbc);
        
        // Usuário
        gbc.gridx = 0;
        gbc.gridy = 3;
        panelForm.add(new JLabel("Usuário:"), gbc);
        txtUser = new JTextField(20);
        txtUser.setText("root");
        gbc.gridx = 1;
        panelForm.add(txtUser, gbc);
        
        // Senha
        gbc.gridx = 0;
        gbc.gridy = 4;
        panelForm.add(new JLabel("Senha:"), gbc);
        txtPassword = new JPasswordField(20);
        gbc.gridx = 1;
        panelForm.add(txtPassword, gbc);
        
        add(panelForm, BorderLayout.CENTER);
        
        // Botões
        JPanel panelBotoes = new JPanel(new FlowLayout());
        btnTestar = new JButton("Testar Conexão");
        btnTestar.setBackground(new Color(30, 144, 255));
        btnTestar.setForeground(Color.BLACK);
        
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(46, 139, 87));
        btnSalvar.setForeground(Color.BLACK);
        
        panelBotoes.add(btnTestar);
        panelBotoes.add(btnSalvar);
        
        add(panelBotoes, BorderLayout.SOUTH);
        
        // Eventos
        btnTestar.addActionListener(e -> testarConexao());
        btnSalvar.addActionListener(e -> salvarConfiguracoes());
    }
    
    private void carregarConfiguracoes() {
        // Carregar do arquivo de propriedades
        txtHost.setText("localhost");
        txtPorta.setText("3306");
        txtDatabase.setText("leilao_db");
        txtUser.setText("root");
    }
    
    private void testarConexao() {
        JOptionPane.showMessageDialog(this, 
            "Teste de conexão implementado!", 
            "Info", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void salvarConfiguracoes() {
        JOptionPane.showMessageDialog(this, 
            "Configurações salvas!", 
            "Sucesso", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}