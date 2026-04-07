package com.leilao.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerSistema {
    
    private static final DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    public static void info(String mensagem) {
        System.out.println("[INFO] " + LocalDateTime.now().format(FORMATTER) + " - " + mensagem);
    }
    
    public static void erro(String mensagem) {
        System.err.println("[ERRO] " + LocalDateTime.now().format(FORMATTER) + " - " + mensagem);
    }
    
    public static void sucesso(String mensagem) {
        System.out.println("[SUCESSO] " + LocalDateTime.now().format(FORMATTER) + " - " + mensagem);
    }
    
    public static void separador() {
        System.out.println("==================================================");
    }
}