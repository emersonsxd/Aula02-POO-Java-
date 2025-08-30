package com.mycompany.aula02;

import javax.swing.*;
import java.awt.event.*;

public class Aula02 {

    public static void main(String[] args) {
        JFrame janela= new JFrame();
        
        janela.setSize(800,600);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        janela.setTitle("Primeira janela");
        
        JButton btnAbrir = new JButton("Abrir");
        btnAbrir.setBounds(300,260,200,30);
        btnAbrir.setLayout(null);
        janela.add(btnAbrir);
        
        btnAbrir.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
               abrirJanela();
            }
        });
    }
    
    public static void abrirJanela(){
        JFrame janela02 = new JFrame();
        JLabel texto = new JLabel("Emerson Arruda Maia", SwingConstants.CENTER);
        
        // Configure the second window
        janela02.setSize(400,200);
        janela02.setTitle("Segunda janela");
        janela02.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        janela02.setLocationRelativeTo(null);
        janela02.setLayout(null);
        
        // Position the text label in the center of the window
        texto.setBounds(50, 80, 300, 30);
        texto.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        
        janela02.add(texto);
        janela02.setVisible(true);
    }
}
