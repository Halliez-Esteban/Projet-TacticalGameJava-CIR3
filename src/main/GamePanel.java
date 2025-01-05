package main;

import army.Group;
import entity.Entity;
import army.TileManager;
import entity.infantry.*;
import entity.vehicle.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GamePanel extends JPanel implements Runnable{

    //Main Menu Settings

    public boolean isOnMainMenu = true;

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
    army.Army tileM = new army.Army(this,inputH);
    TileManager armyGestion = new TileManager(tileM);
    Thread gameThread;

    //Initialisation du curseur

    public int playerX = 0;
    public int playerY = 152; //Begin at 4th row
    int playerSpeed = 48;

    //Initialisation du sélecteur de personnage

    public List<Entity> characterList = InitializeCharacterList();
    public Map<String,Integer> characterListAmount = InitializeCharacterListAmount();

    public Entity characterToAdd = characterList.get(0);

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

            try {
                update(); //Met à jour le jeu
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }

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

    private void update() throws InstantiationException, IllegalAccessException {

        if (!isOnMainMenu) {

            //Mouvement du curseur

            if (!inputH.showRecapitulatif) {

                if (inputH.wheelUp) {

                    int key = -1;

                    for (int i = 0; i < tileM.unitList.size(); i++) {
                        if (characterList.get(i).getName().equals(characterToAdd.getName())) {

                            key = i;
                            break;

                        }
                    }

                    key = (key + 9) % characterList.size();

                    characterToAdd = characterList.get(key);

                    inputH.wheelUp = false;

                    System.out.println(characterToAdd);

                } else if (inputH.wheelDown) {

                    int key = -1;

                    for (int i = 0; i < tileM.unitList.size(); i++) {
                        if (characterList.get(i).getName().equals(characterToAdd.getName())) {

                            key = i;
                            break;

                        }
                    }

                    key = (key + 1) % characterList.size();

                    characterToAdd = characterList.get(key);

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

                    for (int i = 0; i < tileM.unitList.size(); i++) {
                        if (characterList.get(i).getName().equals(characterToAdd.getName())) {

                            key = i;
                            break;

                        }
                    }

                    if ((tileM.mapTiles[playerX][playerY] == null || tileM.mapTiles[playerX][playerY].getName() == characterList.get(key).getName()) && tileM.restingPoints - characterList.get(characterList.indexOf(characterToAdd)).getCost() >= 0 && ((currentFrame % 10 == 0) || inputH.firstLeftClick)) {
                        boolean canBeAdd = true;

                        if (tileM.mapGroups[playerX][playerY] != null) {
                            canBeAdd = tileM.mapGroups[playerX][playerY].addEntity(tileM.mapTiles[playerX][playerY]);
                            tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                        }
                        if (canBeAdd) {
                            addCharacter(key, tileM);
                            tileM.restingPoints -= characterList.get(characterList.indexOf(characterToAdd)).getCost();
                            characterListAmount.computeIfPresent(characterToAdd.getName(), (k, v) -> v + 1);
                            inputH.firstLeftClick = false;
                        }
                    }

                }

                if (inputH.setGroup1) {
                    if (tileM.mapGroups[playerX][playerY] == tileM.groups[0]) {
                        for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                            tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                        tileM.mapGroups[playerX][playerY] = null;
                        inputH.setGroup1 = false;
                    } else {
                        if (tileM.mapGroups[playerX][playerY] != null)
                            for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                        inputH.setGroup1 = false;
                        if (tileM.mapTiles[playerX][playerY] != null && ((tileM.groups[0].getCurrentCost() + tileM.mapTileUnitAmount[playerX][playerY] * tileM.mapTiles[playerX][playerY].getCost()) <= tileM.groups[0].getMaxCost())) {
                            tileM.mapGroups[playerX][playerY] = tileM.groups[0];
                            for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++) {
                                tileM.mapGroups[playerX][playerY].addEntity(tileM.mapTiles[playerX][playerY]);
                                tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                            }
                        }
                    }
                }else if (inputH.setGroup2) {
                        if (tileM.mapGroups[playerX][playerY] == tileM.groups[1]) {
                            for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            tileM.mapGroups[playerX][playerY] = null;
                            inputH.setGroup2 = false;
                        } else {
                            if (tileM.mapGroups[playerX][playerY] != null)
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            inputH.setGroup2 = false;
                            if (tileM.mapTiles[playerX][playerY] != null && ((tileM.groups[1].getCurrentCost() + tileM.mapTileUnitAmount[playerX][playerY] * tileM.mapTiles[playerX][playerY].getCost()) <= tileM.groups[1].getMaxCost())) {
                                tileM.mapGroups[playerX][playerY] = tileM.groups[1];
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].addEntity(tileM.mapTiles[playerX][playerY]);
                                tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                            }
                        }

                    } else if (inputH.setGroup3) {
                        if (tileM.mapGroups[playerX][playerY] == tileM.groups[2]) {
                            for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            tileM.mapGroups[playerX][playerY] = null;
                            inputH.setGroup3 = false;
                        } else {
                            if (tileM.mapGroups[playerX][playerY] != null)
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            inputH.setGroup3 = false;
                            if (tileM.mapTiles[playerX][playerY] != null && ((tileM.groups[2].getCurrentCost() + tileM.mapTileUnitAmount[playerX][playerY] * tileM.mapTiles[playerX][playerY].getCost()) <= tileM.groups[2].getMaxCost())) {
                                tileM.mapGroups[playerX][playerY] = tileM.groups[2];
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].addEntity(tileM.mapTiles[playerX][playerY]);
                                tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                            }
                        }

                    } else if (inputH.setGroup4) {
                        if (tileM.mapGroups[playerX][playerY] == tileM.groups[3]) {
                            for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            tileM.mapGroups[playerX][playerY] = null;
                            inputH.setGroup4 = false;
                        } else {
                            if (tileM.mapGroups[playerX][playerY] != null)
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                            inputH.setGroup4 = false;
                            if (tileM.mapTiles[playerX][playerY] != null && ((tileM.groups[3].getCurrentCost() + tileM.mapTileUnitAmount[playerX][playerY] * tileM.mapTiles[playerX][playerY].getCost()) <= tileM.groups[3].getMaxCost())) {
                                tileM.mapGroups[playerX][playerY] = tileM.groups[3];
                                for (int taille = 0; taille < tileM.mapTileUnitAmount[playerX][playerY]; taille++)
                                    tileM.mapGroups[playerX][playerY].addEntity(tileM.mapTiles[playerX][playerY]);
                                tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                            }
                        }

                    }
                    if (inputH.rightClicked && !inputH.deleteGroup) {

                        if (tileM.mapTiles[playerX][playerY] != null && ((currentFrame % 10 == 0) || inputH.firstRightClick)) {
                            tileM.restingPoints += tileM.mapTiles[playerX][playerY].getCost();
                            characterListAmount.computeIfPresent(tileM.mapTiles[playerX][playerY].getName(), (k, v) -> v - 1);
                            if (tileM.mapGroups[playerX][playerY] != null) {
                                tileM.mapGroups[playerX][playerY].removeEntity(tileM.mapTiles[playerX][playerY]);
                                tileM.mapGroups[playerX][playerY].displayGroupWithStats();
                            }
                            tileM.mapTileUnitAmount[playerX][playerY]--;
                            if (tileM.mapTileUnitAmount[playerX][playerY] == 0) {
                                tileM.mapTiles[playerX][playerY] = null;
                                tileM.mapGroups[playerX][playerY] = null;
                            }
                            inputH.firstRightClick = false;
                        }

                    }

                    if (inputH.rightClicked && inputH.deleteGroup && tileM.mapGroups[playerX][playerY] != null) {

                        Group groupToClean = tileM.mapGroups[playerX][playerY];

                        for (int row = 0; row < tileM.mapGroups.length; row++) {
                            for (int col = 0; col < tileM.mapGroups[row].length; col++) {

                                if (tileM.mapGroups[row][col] == groupToClean) {

                                    for (int i = 0; i < tileM.mapTileUnitAmount[row][col]; i++) {
                                        tileM.restingPoints += tileM.mapTiles[row][col].getCost();
                                        characterListAmount.computeIfPresent(tileM.mapTiles[row][col].getName(), (k, v) -> v - 1);
                                    }

                                    tileM.mapGroups[row][col] = null;
                                    tileM.mapTiles[row][col] = null;
                                    tileM.mapTileUnitAmount[row][col] = 0;

                                }

                                groupToClean.clearGroup();
                                inputH.deleteGroup = false;
                                inputH.rightClicked=false;
                                inputH.firstRightClick=false;

                            }
                        }

                    }
                }
            }

        }

        public void addCharacter (Integer key, army.Army tileM) throws InstantiationException, IllegalAccessException {

            Entity newEntity = tileM.unitList.get(key).getClass().newInstance();
            tileM.mapTiles[playerX][playerY] = newEntity;
            tileM.mapTileUnitAmount[playerX][playerY]++;
            System.out.println("Summoned");
            System.out.println(tileM.mapTileUnitAmount[playerX][playerY] + " units here.");

        }

        public void paintComponent (Graphics g){

            BufferedImage background = null;
            BufferedImage title = null;
            BufferedImage cursor = null;
            BufferedImage previewCadre = null;
            BufferedImage previewUnit = null;
            BufferedImage inGameBG = null;
            BufferedImage detailBG = null;
            BufferedImage controlImage = null;

            try {
                background = ImageIO.read((getClass().getResourceAsStream("/Sprites/Background-Screen.png")));
                title = ImageIO.read((getClass().getResourceAsStream("/Sprites/World_of_Wargame_.png")));
                cursor = ImageIO.read((getClass().getResourceAsStream("/Sprites/Curseur.png")));
                previewCadre = ImageIO.read((getClass().getResourceAsStream("/Sprites/Preview-Cadre.png")));
                inGameBG = ImageIO.read((getClass().getResourceAsStream("/Sprites/inGame-Background.png")));
                detailBG = ImageIO.read((getClass().getResourceAsStream("/Sprites/detail-Background.png")));
                controlImage = null; // Placeholder for control images

            } catch (IOException e) {
                e.printStackTrace();
            }

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;

            //Background Image Main Menu
            if (isOnMainMenu) {

                g.drawImage(background, 0, 0, 770, 580, null);
                g.drawImage(title, this.screenWidth - 270, -10, 270, 270, null);

            }

            //Création du curseur

            if (!isOnMainMenu) {

                //Jeu

                if (!inputH.showRecapitulatif && !inputH.showHelp) {
                    g.drawImage(inGameBG, 0, 0, 770, 580, null);

                    g2.setColor(Color.ORANGE);
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 32));

                    armyGestion.draw(g2);

                    g2.setColor(Color.ORANGE);
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));

                    g.drawImage(cursor, playerX - tileSize / 2 - 10, playerY - tileSize / 2 - 10, 115, 115, null);

                    g2.drawString(tileM.armyName, tileSize * 8 - tileM.armyName.length() * 12, tileSize);

                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));

                    g2.drawString(tileM.restingPoints.toString() + " / " + tileM.armyPoints, tileSize * 8 - (tileM.restingPoints + " / " + tileM.armyPoints.toString()).length() * 8, tileSize * 2);

                    try {
                        previewUnit = ImageIO.read((getClass().getResourceAsStream("/Sprites/" + characterToAdd.getName() + "-Up.png")));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    g2.setColor(Color.RED);
                    g2.setFont(new Font("Engravers MT", Font.BOLD, 12));
                    g.drawString(String.valueOf(characterToAdd.getCost()), 2 * tileSize - 15, 2 * tileSize + 10);

                    g.drawImage(previewCadre, -tileSize / 2 - tileSize / 4, -tileSize / 2 - tileSize / 4, 200, 200, null);
                    g.drawImage(previewUnit, 30, 25, 75, 75, null);

                    g2.setColor(Color.ORANGE);
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));
                }
                //Récapitulatif
                else if (inputH.showRecapitulatif && !inputH.showHelp) {

                    g.drawImage(detailBG, 0, 0, 770, 580, null);

                    g2.setColor(Color.ORANGE);
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));

                    g2.drawString(tileM.armyName, tileSize * 8 - tileM.armyName.length() * 12, tileSize);

                    g2.setFont(new Font("Engravers MT", Font.BOLD, 16));
                    g2.setBackground(Color.black);

                    for (int i = 0; i < tileM.groups.length; i++) {
                        int unitAmount = 0;

                        for (Entity key : tileM.groups[i].getTabEntity().keySet())
                            unitAmount += tileM.groups[i].getTabEntity().get(key);

                        Color color = new Color(tileM.groups[i].color.getRed(), tileM.groups[i].color.getGreen(), tileM.groups[i].color.getBlue());
                        g2.setColor(color);

                        g2.drawString(tileM.groups[i].getGroupName() + " : " + unitAmount + " unit(s)", tileSize + 7 * tileSize * (i % 2), tileSize * 4 + tileSize * (i / 2));
                    }
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 12));
                    g2.setColor(Color.WHITE);
                    for (int i = 0; i < tileM.unitList.size(); i++) {

                        BufferedImage unit = characterList.get(i).getSprite()[0];
                        g.drawImage(unit, 50 + (screenWidth / 3 + 80) * (i / 5), 200 + tileSize * (i + 1) - (240) * (i / 5), 45, 45, null);
                        g2.drawString(characterList.get(i).getName() + " : " + characterListAmount.get(characterList.get(i).getName()) + " unit(s)", 120 + (screenWidth / 3 + 80) * (i / 5), tileSize * (i + 2) + 180 - (240) * (i / 5));

                    }
                }

                // Help Menu
                else if (!inputH.showRecapitulatif && inputH.showHelp) {

                    g.drawImage(detailBG, 0, 0, 770, 580, null);

                    g2.setColor(Color.ORANGE);
                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 24));

                    g2.drawString(tileM.armyName, tileSize * 8 - tileM.armyName.length() * 12, tileSize);

                    g2.setFont(new Font("Engravers MT", Font.BOLD, 16));
                    g2.setBackground(Color.black);

                    g2.setFont(new Font("Engravers MT", Font.PLAIN, 16));
                    g2.setColor(Color.WHITE);
                    g2.drawString("Clic gauche: place une unité", tileSize, tileSize * 4);
                    g2.drawString("Clic droit: enleve une unité", tileSize, tileSize * 5);
                    g2.drawString("SHIFT + clic droit: enleve tout le groupe", tileSize, tileSize * 6);
                    g2.drawString("1: active le premier groupe", tileSize, tileSize * 7);
                    g2.drawString("2: active le deuxième groupe", tileSize, tileSize * 8);
                    g2.drawString("3: active le troisième groupe", tileSize, tileSize * 9);
                    g2.drawString("4: active le quatrième groupe", tileSize, tileSize * 10);
                    g2.drawString("I: affiche le récapitulatif des unités", tileSize, tileSize * 11);
                }

                g2.dispose();
            }

        }

        public List<Entity> InitializeCharacterList () {

            List<Entity> tmp = new ArrayList<>();

            tmp.add(new Soldier());
            tmp.add(new RPG_soldier());
            tmp.add(new Silent_soldier());
            tmp.add(new Cyber_soldier());
            tmp.add(new Medic());
            tmp.add(new Transport_Airplane());
            tmp.add(new Assault_Airplane());
            tmp.add(new Assault_Vehicle());
            tmp.add(new Tank());
            tmp.add(new Armored_tank());

            return tmp;
        }

        public Map<String, Integer> InitializeCharacterListAmount () {

            Map<String, Integer> tmp = new HashMap<>();

            tmp.put("Soldier", 0);
            tmp.put("RPG-Soldier", 0);
            tmp.put("Silent-Soldier", 0);
            tmp.put("Cyber-Soldier", 0);
            tmp.put("Medic", 0);
            tmp.put("Transport-Airplane", 0);
            tmp.put("Assault-Airplane", 0);
            tmp.put("Assault-Vehicle", 0);
            tmp.put("Tank", 0);
            tmp.put("Armored-Tank", 0);

            return tmp;
        }

}
