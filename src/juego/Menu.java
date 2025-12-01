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
import java.awt.event.*;

public class Menu extends JFrame {
    private JTextField nameField;
    
    public Menu() {
        setTitle("Culebrita Retro");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        JLabel nameLabel = new JLabel("Ingrese su nombre:");
        nameField = new JTextField(30);
        JButton startButton = new JButton("Iniciar Juego");
        
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String playerName = nameField.getText();
                new GameWindow(playerName).setVisible(true);
                dispose();
            }
        });
        
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(startButton);
        
        add(panel);
    }
    
    public static void main(String[] args) {
        new Menu().setVisible(true);
    }
}




