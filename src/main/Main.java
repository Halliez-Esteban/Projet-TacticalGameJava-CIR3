package main;

import entity.Entity;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;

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

        JTextField groupTextInput = getJTextField(gamePanel);

        JTextField armyPoints = getJPointsTextField(gamePanel);

        JButton startButton = getjButton(gamePanel, groupTextInput, armyPoints);


        //ProgressBar progressBar = new ProgressBar();

        displayGamePanel(gamePanel, startButton, groupTextInput, armyPoints);

        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);
        window.setSize(gamePanel.screenWidth,gamePanel.screenHeight);

    }

    private static void displayGamePanel(GamePanel gamePanel, JButton startButton, JTextField textInput, JTextField armyPoints){

        for(int i=0;i<19;i++) {

            JButton uselessBtn = new JButton();
            uselessBtn.setVisible(false);

            gamePanel.add(uselessBtn);
        }

        gamePanel.add(textInput);

        for(int i=0;i<2;i++) {

            JButton uselessBtn = new JButton();
            uselessBtn.setVisible(false);

            gamePanel.add(uselessBtn);
        }

        gamePanel.add(armyPoints);

        for(int i=0;i<2;i++) {

            JButton uselessBtn = new JButton();
            uselessBtn.setVisible(false);

            gamePanel.add(uselessBtn);
        }

        gamePanel.add(startButton);

    }

    private static JTextField getJTextField (GamePanel gamePanel){

        JTextField saisieNom = new JTextField("Army Name",20);
        final boolean[] alreadyClicked = {false};
        saisieNom.addMouseListener(new MouseListener() {

            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                if(e.getButton()==1 && !alreadyClicked[0]){
                    saisieNom.setText("");
                    alreadyClicked[0] = true;
                }
            }

            public void mouseReleased(MouseEvent e) {

            }

            public void mouseEntered(MouseEvent e) {

            }

            public void mouseExited(MouseEvent e) {

            }

            ;

        });
        saisieNom.setFont(new Font("Engravers MT", Font.PLAIN, 18));
        saisieNom.setToolTipText("Add a badass name for your army !");
        saisieNom.setHorizontalAlignment(JTextField.CENTER);
        saisieNom.setBackground(Color.LIGHT_GRAY);
        return saisieNom;

    }

    private static JTextField getJPointsTextField (GamePanel gamePanel){

        JTextField saisiePoints = new JTextField("Army Points",20);
        final boolean[] alreadyClicked = {false};
        saisiePoints.addMouseListener(new MouseListener() {

            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                if(e.getButton()==1 && !alreadyClicked[0]){
                    saisiePoints.setText("");
                    alreadyClicked[0] = true;
                }
            }

            public void mouseReleased(MouseEvent e) {

            }

            public void mouseEntered(MouseEvent e) {

            }

            public void mouseExited(MouseEvent e) {

            }

            ;

        });
        saisiePoints.setFont(new Font("Engravers MT", Font.PLAIN, 15));
        saisiePoints.setToolTipText("Add your amount of points In-Game");
        saisiePoints.setHorizontalAlignment(JTextField.CENTER);
        saisiePoints.setBackground(Color.LIGHT_GRAY);
        saisiePoints.setSelectedTextColor(Color.YELLOW);
        return saisiePoints;

    }

    private static JButton getjButton(GamePanel gamePanel,JTextField textInput, JTextField armyPoints) {

        JButton startButton = new JButton("Launch");
        startButton.setPreferredSize(new Dimension(500, 60));
        startButton.setFocusable(false);
        startButton.setBackground(Color.gray);
        startButton.setForeground(Color.orange);
        startButton.setFont(new Font("Engravers MT", Font.PLAIN, 32));
        startButton.setToolTipText("Launch the conceptor ;)");
        startButton.setMargin(new Insets(10,10,10,10));

        startButton.addActionListener(e -> {

            gamePanel.isOnMainMenu=false;
            startButton.getParent().remove(startButton);

            gamePanel.groupName=textInput.getText();
            textInput.getParent().remove(textInput);

            try{
                gamePanel.armyPoints=Integer.parseInt(armyPoints.getText());
                gamePanel.restingPoints=Integer.parseInt(armyPoints.getText());
            }
            catch(Exception e2){
                gamePanel.armyPoints=0;
                gamePanel.restingPoints=0;
            }

            armyPoints.getParent().remove(armyPoints);

            System.out.println(gamePanel.groupName);
            System.out.println(gamePanel.armyPoints);

        });

        return startButton;
    }
}