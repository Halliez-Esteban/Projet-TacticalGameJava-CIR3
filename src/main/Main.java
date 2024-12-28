package main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        //Initialisation de la fenêtre

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("World Of Wargame");

        //Lancement du jeu

        GamePanel gamePanel = new GamePanel();
        gamePanel.startGameThread();

        JButton startButton = getjButton(gamePanel);

        //ProgressBar progressBar = new ProgressBar();

        displayGamePanel(gamePanel, startButton);

        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);



    }

    private static void displayGamePanel(GamePanel gamePanel, JButton startButton){

        for(int i=0;i<19;i++) {

            JButton uselessBtn = new JButton();
            uselessBtn.setVisible(false);

            gamePanel.add(uselessBtn);
        }

        gamePanel.add(startButton);

    }

    private static JButton getjButton(GamePanel gamePanel) {

        JButton startButton = new JButton("Launch");
        startButton.setPreferredSize(new Dimension(500, 60));
        startButton.setFocusable(false);
        startButton.setBackground(Color.gray);
        startButton.setForeground(Color.orange);
        startButton.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 36));
        startButton.setToolTipText("Launch the conceptor ;)");
        startButton.setMargin(new Insets(10,10,10,10));

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                gamePanel.isOnMainMenu=false;
                startButton.getParent().remove(startButton);

            }
        });

        return startButton;
    }
}