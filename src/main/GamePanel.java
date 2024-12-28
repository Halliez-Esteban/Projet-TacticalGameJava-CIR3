package main;

import entity.Entity;
import entity.Soldat;
import entity.TileManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class GamePanel extends JPanel implements Runnable{

    //Main Menu Settings

    public boolean isOnMainMenu = true;

    //Screen settings

    final int originalTileSize = 16; //16*16 pixels
    final int scale = 3;

    public final int tileSize = originalTileSize*scale; //48*48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12 ;
    public final int screenWidth = tileSize*maxScreenCol;
    public final int screenHeight = tileSize*maxScreenRow;

    int FPS = 60;
    public int currentFrame = 0 ;

    //Prise en compte des entrées clavier et souris

    TileManager tileM = new TileManager(this);
    InputsHandler inputH = new InputsHandler();
    Thread gameThread;

    //Initialisation du curseur

    public int playerX = 0;
    public int playerY = 0;
    int playerSpeed = 48;

    //Initialisation du sélecteur de personnage

    Entity characterToAdd= new Soldat();

    //Création de la fenêtre de jeu

    public GamePanel(){

        this.setLayout(new GridLayout(8,3));
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addMouseListener(inputH);
        this.addKeyListener(inputH);
        this.setFocusable(true);

    }

    //Lancement d'un thread qui affiche et update la fenêtre

    public void startGameThread(){

        gameThread = new Thread(this);
        gameThread.start();

    }

    @Override
    public void run() {

        double drawInterval= (double) 1000000000 /FPS; // Configuration 60FPS
        double nextDrawTime= System.nanoTime()+drawInterval;

        while(gameThread!=null){

            update(); //Met à jour le jeu
             
            repaint(); //"Redessine" la scène
            try {

                double remainingTime=nextDrawTime-System.nanoTime();
                remainingTime=remainingTime/1000000;

                if(remainingTime<0){
                    remainingTime=0;
                }
                Thread.sleep((long)remainingTime);
                currentFrame++;
                if(currentFrame>FPS)currentFrame=0;

                nextDrawTime+=drawInterval;

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

    private void update() {

        if(!isOnMainMenu) {

            //Mouvement du curseur

            if (inputH.UpPressed && inputH.canMove && (playerY - playerSpeed) >= 0) {

                playerY -= playerSpeed;
                inputH.canMove = false;

                System.out.println(" X : " + playerX + " / Y : " + playerY);

            } else if (inputH.RightPressed && inputH.canMove && (playerX - playerSpeed) <= 670) {

                playerX += playerSpeed;
                inputH.canMove = false;

                System.out.println(" X : " + playerX + " / Y : " + playerY);

            } else if (inputH.DownPressed && inputH.canMove && (playerY - playerSpeed) <= 460) {

                playerY += playerSpeed;
                inputH.canMove = false;

                System.out.println(" X : " + playerX + " / Y : " + playerY);

            } else if (inputH.LeftPressed && inputH.canMove && (playerX - playerSpeed) >= 0) {

                playerX -= playerSpeed;
                inputH.canMove = false;
                System.out.println(" X : " + playerX + " / Y : " + playerY);
            }

            if (inputH.leftClicked) {

                tileM.mapTileNum[playerX][playerY] = 0;

            }
        }
        if (inputH.rightClicked) {

            tileM.mapTileNum[playerX][playerY]=-1;

        }

    }

    public void paintComponent(Graphics g){

        BufferedImage background = null;
        BufferedImage title = null;

        try{
            background = ImageIO.read((getClass().getResourceAsStream("/Sprites/MainScreenBG.png")));
            title = ImageIO.read((getClass().getResourceAsStream("/Sprites/World_of_Wargame.png")));

        }catch(IOException e){
            e.printStackTrace();
        }

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        //Background Image Main Menu
        if(isOnMainMenu) {

            g.drawImage(background, 0, 0, 770, 580, null);
            g.drawImage(title, this.screenWidth - 270, 80, 270, 270, null);

        }

        //Création du curseur

        if(!isOnMainMenu) {

            g2.setColor(Color.white);

            tileM.draw(g2);

            g2.fillRect(playerX, playerY, tileSize, tileSize);

            g2.dispose();
        }

    }

}
