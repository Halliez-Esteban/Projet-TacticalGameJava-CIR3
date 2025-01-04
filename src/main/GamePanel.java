package main;

import entity.TileManager;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GamePanel extends JPanel implements Runnable{

    //Main Menu Settings

    public boolean isOnMainMenu = true;
    public String groupName = "";
    public Integer armyPoints=0;
    public Integer restingPoints=0;
    public Color groupColors[]={new Color(255,0,0,70),new Color(0,255,0,70),new Color(0,0,255,70),new Color(255,0,255,70)};
    public JTextField name;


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

    InputsHandler inputH = new InputsHandler();
    TileManager tileM = new TileManager(this,inputH);
    Thread gameThread;

    //Initialisation du curseur

    public int playerX = 0;
    public int playerY = 152; //Begin at 4th row
    int playerSpeed = 48;

    //Initialisation du sélecteur de personnage

    public String characterToAdd= "Soldier";

    public String[] characterList = InitializeCharacterList();
    public Map<String,Integer> characterListPoints = InitializeCharacterListPoints();
    public Map<String,Integer> characterListAmount = InitializeCharacterListAmount();


    //Création de la fenêtre de jeu

    public GamePanel(){

        this.setLayout(new GridLayout(10,3));
        this.setPreferredSize(new Dimension(screenWidth*2,screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addMouseListener(inputH);
        this.addKeyListener(inputH);
        this.addMouseWheelListener(inputH);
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

            if(!inputH.showRecapitulatif) {

                if (inputH.wheelUp) {

                    int key = -1;

                    for (int i = 0; i < tileM.tile.size(); i++) {
                        if (characterList[i].equals(characterToAdd)) {

                            key = i;
                            break;

                        }
                    }

                    key = (key + 9) % tileM.tile.size();

                    characterToAdd = characterList[key];

                    inputH.wheelUp = false;

                    System.out.println(characterToAdd);

                } else if (inputH.wheelDown) {

                    int key = -1;

                    for (int i = 0; i < tileM.tile.size(); i++) {
                        if (characterList[i].equals(characterToAdd)) {

                            key = i;
                            break;

                        }
                    }

                    key = (key + 1) %tileM.tile.size();

                    characterToAdd = characterList[key];

                    inputH.wheelDown = false;

                    System.out.println(characterToAdd);

                }

                if (inputH.UpPressed && inputH.canMove && (playerY - playerSpeed) >= 152) {

                    tileM.mapNames[playerX][playerY] = name.getText();
                    playerY -= playerSpeed;
                    inputH.canMove = false;
                    name.setText(tileM.mapNames[playerX][playerY]);

                    System.out.println(" X : " + playerX + " / Y : " + playerY);

                } else if (inputH.RightPressed && inputH.canMove && (playerX + playerSpeed) <= 530) {

                    tileM.mapNames[playerX][playerY] = name.getText();
                    playerX += playerSpeed;
                    inputH.canMove = false;
                    name.setText(tileM.mapNames[playerX][playerY]);

                    System.out.println(" X : " + playerX + " / Y : " + playerY);

                } else if (inputH.DownPressed && inputH.canMove && (playerY + playerSpeed) <= 490) {

                    tileM.mapNames[playerX][playerY] = name.getText();
                    playerY += playerSpeed;
                    inputH.canMove = false;
                    name.setText(tileM.mapNames[playerX][playerY]);

                    System.out.println(" X : " + playerX + " / Y : " + playerY);

                } else if (inputH.LeftPressed && inputH.canMove && (playerX - playerSpeed) >= 0) {

                    tileM.mapNames[playerX][playerY] = name.getText();
                    playerX -= playerSpeed;
                    inputH.canMove = false;
                    name.setText(tileM.mapNames[playerX][playerY]);
                    System.out.println(" X : " + playerX + " / Y : " + playerY);
                }

                if (inputH.leftClicked) {

                    int key = -1;

                    for (int i = 0; i < tileM.tile.size(); i++) {
                        if (characterList[i].equals(characterToAdd)) {

                            key = i;
                            break;

                        }
                    }

                    if ((tileM.mapTileNum[playerX][playerY] == -1 || tileM.mapTileNum[playerX][playerY]==key)&& restingPoints - characterListPoints.get(characterToAdd) >= 0 && ((currentFrame%10==0)||inputH.firstLeftClick)) {
                        addCharacter(key, tileM);
                        restingPoints -= characterListPoints.get(characterToAdd);
                        characterListAmount.computeIfPresent(characterToAdd, (k, v) -> v + 1);
                        inputH.firstLeftClick=false;
                    }

                }

                if(inputH.setGroup1){
                    if(tileM.mapGroups[playerX][playerY]==0)tileM.mapGroups[playerX][playerY]=-1;
                    else tileM.mapGroups[playerX][playerY]=0;
                    inputH.setGroup1=false;
                }
                else if(inputH.setGroup2){
                    if(tileM.mapGroups[playerX][playerY]==1)tileM.mapGroups[playerX][playerY]=-1;
                    else tileM.mapGroups[playerX][playerY]=1;
                    inputH.setGroup2=false;
                }
                else if(inputH.setGroup3){
                    if(tileM.mapGroups[playerX][playerY]==2)tileM.mapGroups[playerX][playerY]=-1;
                    else tileM.mapGroups[playerX][playerY]=2;
                    inputH.setGroup3=false;
                }
                else if(inputH.setGroup4){
                    if(tileM.mapGroups[playerX][playerY]==3)tileM.mapGroups[playerX][playerY]=-1;
                    else tileM.mapGroups[playerX][playerY]=3;
                    inputH.setGroup4=false;
                }
            }
            if (inputH.rightClicked) {

                if (tileM.mapTileNum[playerX][playerY] != -1 && ((currentFrame%10==0)||inputH.firstLeftClick)) {
                    restingPoints += characterListPoints.get(characterList[tileM.mapTileNum[playerX][playerY]]);
                    characterListAmount.computeIfPresent(characterList[tileM.mapTileNum[playerX][playerY]], (k, v) -> v - 1);
                    tileM.mapTileUnitAmount[playerX][playerY]--;
                    if(tileM.mapTileUnitAmount[playerX][playerY]==0) tileM.mapTileNum[playerX][playerY] = -1;
                    inputH.firstRightClick=false;
                }

            }
        }

    }

    public void addCharacter(Integer key, TileManager tileM){

        tileM.mapTileNum[playerX][playerY] = key;
        tileM.mapTileUnitAmount[playerX][playerY]++;
        System.out.println("Summoned");
        System.out.println(tileM.mapTileUnitAmount[playerX][playerY]+" units here.");

    }

    public void paintComponent(Graphics g){

        BufferedImage background = null;
        BufferedImage title = null;
        BufferedImage cursor = null;
        BufferedImage previewCadre = null;
        BufferedImage previewUnit = null;
        BufferedImage inGameBG = null;
        BufferedImage detailBG = null;


        try{
            background = ImageIO.read((getClass().getResourceAsStream("/Sprites/Background-Screen.png")));
            title = ImageIO.read((getClass().getResourceAsStream("/Sprites/World_of_Wargame_.png")));
            cursor = ImageIO.read((getClass().getResourceAsStream("/Sprites/Curseur.png")));
            previewCadre = ImageIO.read((getClass().getResourceAsStream("/Sprites/Preview-Cadre.png")));
            inGameBG = ImageIO.read((getClass().getResourceAsStream("/Sprites/inGame-Background.png")));
            detailBG = ImageIO.read((getClass().getResourceAsStream("/Sprites/detail-Background.png")));

        }catch(IOException e){
            e.printStackTrace();
        }

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        //Background Image Main Menu
        if(isOnMainMenu) {

            g.drawImage(background, 0, 0, 770, 580, null);
            g.drawImage(title, this.screenWidth - 270, -10, 270, 270, null);

        }

        //Création du curseur

        if(!isOnMainMenu) {

            //Jeu

            if(!inputH.showRecapitulatif) {
                g.drawImage(inGameBG, 0, 0, 770, 580, null);

                g2.setColor(Color.ORANGE);
                g2.setFont(new Font("Engravers MT", Font.PLAIN, 32));

                tileM.draw(g2);

                g2.setColor(Color.ORANGE);
                g2.setFont(new Font("Engravers MT", Font.PLAIN, 32));

                g.drawImage(cursor, playerX - tileSize / 2 - 10, playerY - tileSize / 2 - 10, 115, 115, null);

                g.drawImage(previewCadre, -tileSize / 2 - tileSize / 4, -tileSize / 2 - tileSize / 4, 200, 200, null);

                g2.drawString(groupName, tileSize * 8 - groupName.length() * 16, tileSize);

                g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));

                g2.drawString(restingPoints.toString() + " / " + armyPoints, tileSize * 8 - (restingPoints+ " / " + armyPoints.toString()).length() * 8, tileSize * 2);

                try {
                    previewUnit = ImageIO.read((getClass().getResourceAsStream("/Sprites/" + characterToAdd + "-Up.png")));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                g.drawImage(previewUnit, 30, 25, 75, 75, null);
            }
            //Récapitulatif
            else {

                g.drawImage(detailBG, 0, 0, 770, 580, null);

                g2.setColor(Color.ORANGE);
                g2.setFont(new Font("Engravers MT", Font.PLAIN, 32));

                g2.drawString(groupName, tileSize * 8 - groupName.length() * 16, tileSize);

                g2.setFont(new Font("Engravers MT", Font.PLAIN, 12));
                g2.setColor(Color.WHITE);

                for (int i = 0; i < tileM.tile.size(); i++) {

                    BufferedImage unit = null;

                    try {
                        unit = ImageIO.read((getClass().getResourceAsStream("/Sprites/" + characterList[i] + "-Up.png")));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    g.drawImage(unit, 50+(screenWidth/3+80)*(i/5),   200+tileSize * (i+1)-(240)*(i/5), 45, 45, null);
                    g2.drawString(characterList[i] + " : "+characterListAmount.get(characterList[i])+" unit(s)", 120+(screenWidth/3+80)*(i/5),  tileSize * (i+2)+180-(240)*(i/5));

                }
            }

            g2.dispose();
        }

    }

    public String[] InitializeCharacterList(){

        String[] tmp= new String[tileM.tile.size()];

        tmp[0]=("Soldier");
        tmp[1]=("RPG-Soldier");
        tmp[2]=("Silent-Soldier");
        tmp[3]=("Cyber-Soldier");
        tmp[4]=("Medic");
        tmp[5]=("Transport-Airplane");
        tmp[6]=("Assault-Airplane");
        tmp[7]=("Assault-Vehicle");
        tmp[8]=("Tank");
        tmp[9]=("Armored-Tank");

        return tmp;
    }

    public Map<String,Integer> InitializeCharacterListPoints(){

        Map<String,Integer> tmp= new HashMap<>();

        tmp.put("Soldier",50);
        tmp.put("RPG-Soldier",100);
        tmp.put("Silent-Soldier",120);
        tmp.put("Cyber-Soldier",150);
        tmp.put("Medic",60);
        tmp.put("Transport-Airplane",250);
        tmp.put("Assault-Airplane",300);
        tmp.put("Assault-Vehicle",250);
        tmp.put("Tank",320);
        tmp.put("Armored-Tank",400);

        return tmp;
    }

    public Map<String,Integer> InitializeCharacterListAmount(){

        Map<String,Integer> tmp= new HashMap<>();

        tmp.put("Soldier",0);
        tmp.put("RPG-Soldier",0);
        tmp.put("Silent-Soldier",0);
        tmp.put("Cyber-Soldier",0);
        tmp.put("Medic",0);
        tmp.put("Transport-Airplane",0);
        tmp.put("Assault-Airplane",0);
        tmp.put("Assault-Vehicle",0);
        tmp.put("Tank",0);
        tmp.put("Armored-Tank",0);

        return tmp;
    }

}
