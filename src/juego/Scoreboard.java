/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package juego;

/**
 *
 * @author Montero Lopez Andres Armando
 *         Rodriiguez Garcia Erik Yair
 *         Cordero Calbo Maria Angelica
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Scoreboard extends JFrame {
    private JTable table;
    private String playerName;
    private int score;

    public Scoreboard(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
        setTitle("Tabla de Clasificaciones");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columnNames = {"Nombre", "Puntaje"};
        Object[][] data = {
            {playerName, score}, 
            {"jose", 80},    
            {"karla", 80},    
            {"chepito", 10},    
            {"andres", 50},    
            {"angi", 10},    
        };

        table = new JTable(data, columnNames);

        JButton menuButton = new JButton("Volver al Menú");
        menuButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Menu().setVisible(true);
                dispose();
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(menuButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    public static void main(String[] args) {
        new Scoreboard("Jugador", 100).setVisible(true);
    }
}


