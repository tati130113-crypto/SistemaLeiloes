package com.leilao.launch;

import com.leilao.view.TelaInicial;
import javax.swing.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InicializadorSistema {
    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(LocalDateTime.now().format(FORMATTER) + " - Iniciando Sistema de Leilões...");
        
        // Configurar Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            System.out.println(LocalDateTime.now().format(FORMATTER) + " - Look and Feel configurado");
        } catch (Exception e) {
            System.err.println(LocalDateTime.now().format(FORMATTER) + " - Erro ao configurar Look and Feel: " + e.getMessage());
        }
        
        // Iniciar aplicação
        SwingUtilities.invokeLater(() -> {
            try {
                TelaInicial telaInicial = new TelaInicial();
                telaInicial.setVisible(true);
                System.out.println(LocalDateTime.now().format(FORMATTER) + " - Sistema iniciado com sucesso!");
                System.out.println("==================================================");
            } catch (Exception e) {
                System.err.println(LocalDateTime.now().format(FORMATTER) + " - Erro fatal: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Erro ao iniciar o sistema!\n" + e.getMessage(),
                    "Erro Fatal",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}