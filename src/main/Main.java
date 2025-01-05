package main;

import entity.Entity;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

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

        JTextField groupTextInput = getJTextField();

        JTextField armyPoints = getJPointsTextField();

        JTextField name = getJNameTextField();

        JButton startButton = getjButton(gamePanel, groupTextInput, armyPoints,name);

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

    private static void displayGamePanelInGame(GamePanel gamePanel, JTextField textInput){

        for(int i=0;i<4;i++) {

            JButton uselessBtn = new JButton();
            uselessBtn.setVisible(false);

            gamePanel.add(uselessBtn);
        }

        gamePanel.add(textInput);
        gamePanel.name=textInput;

    }

    private static JTextField getJTextField (){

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

        });
        saisieNom.setFont(new Font("Engravers MT", Font.PLAIN, 18));
        saisieNom.setToolTipText("Add a badass name for your army !");
        saisieNom.setHorizontalAlignment(JTextField.CENTER);
        saisieNom.setBackground(Color.LIGHT_GRAY);
        return saisieNom;

    }

    private static JTextField getJPointsTextField (){

        JTextField saisiePoints = new JTextField("Army Points (2500)",20);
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


        });
        saisiePoints.setFont(new Font("Engravers MT", Font.PLAIN, 15));
        saisiePoints.setToolTipText("Add your amount of points In-Game");
        saisiePoints.setHorizontalAlignment(JTextField.CENTER);
        saisiePoints.setBackground(Color.LIGHT_GRAY);
        saisiePoints.setSelectedTextColor(Color.YELLOW);
        return saisiePoints;

    }

    private static JTextField getJNameTextField (){

        JTextField saisieNom = new JTextField("",20);
        saisieNom.setFont(new Font("Engravers MT", Font.PLAIN, 15));
        saisieNom.setToolTipText("Add your group name");
        saisieNom.setHorizontalAlignment(JTextField.CENTER);
        saisieNom.setBackground(Color.LIGHT_GRAY);
        saisieNom.setSelectedTextColor(Color.YELLOW);
        return saisieNom;

    }

    private static JButton getjButton(GamePanel gamePanel,JTextField textInput, JTextField armyPoints,JTextField unitName) {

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

            gamePanel.tileM.armyName=textInput.getText();
            textInput.getParent().remove(textInput);
            if (gamePanel.tileM.armyName.equals("Army Name") || gamePanel.tileM.armyName.equals("")){
                gamePanel.tileM.armyName="Army";
            }

            try{
                int points=Math.max(0,Integer.parseInt(armyPoints.getText()));
                gamePanel.tileM.armyPoints=points;
                gamePanel.tileM.restingPoints=points;
            }
            catch(Exception e2){
                gamePanel.tileM.armyPoints=0;
                gamePanel.tileM.restingPoints=0;
            }

            armyPoints.getParent().remove(armyPoints);

            gamePanel.setLayout(new GridLayout(10,5));


            displayGamePanelInGame( gamePanel, unitName);

            System.out.println(gamePanel.tileM.armyName);
            System.out.println(gamePanel.tileM.armyPoints);

            if(armyPoints.getText().equals("Army Points") || armyPoints.getText().equals("")){
                gamePanel.tileM.armyPoints=0;
                gamePanel.tileM.restingPoints=0;
            }

            //si army point <= 0 alors army Points = 2500 par défaut

            if(gamePanel.tileM.armyPoints<=0){
                gamePanel.tileM.armyName += " (Default)";
                gamePanel.tileM.armyPoints=2500;
                gamePanel.tileM.restingPoints=2500;
            }



            startButton.getParent().remove(startButton);

        });

        return startButton;
    }
}