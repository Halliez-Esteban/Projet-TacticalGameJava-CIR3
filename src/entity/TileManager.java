package entity;

import main.GamePanel;
import main.InputsHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;

public class TileManager {

    GamePanel gp;
    Tile[] tile;
    public int mapTileNum[][];
    public int mapTileUnitAmount[][];

    public TileManager(GamePanel gp, InputsHandler inputH){

        this.gp = gp;
        tile = new Tile[10];

        mapTileNum = new int[gp.screenWidth * 5][gp.screenHeight * 5];
        mapTileUnitAmount = new int[gp.screenWidth * 5][gp.screenHeight * 5];

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {
                mapTileNum[i][j] = -1; // -1 -> pas d'unité
                mapTileUnitAmount[i][j] = 0; // Nombre d'unité à cette case
                inputH.leftClicked=false;
            }
        }

        getTileImage();

    }

    public void getTileImage(){

        try{

            tile[0] = new Tile();
            tile[0].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier-Up.png")));
            tile[0].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier_Down.png")));

            tile[1] = new Tile();
            tile[1].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/RPG-Soldier-Up.png")));
            tile[1].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/RPG-Soldier-Down.png")));

            tile[2] = new Tile();
            tile[2].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Silent-Soldier-Up.png")));
            tile[2].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Silent-Soldier-Down.png")));

            tile[3] = new Tile();
            tile[3].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Cyber-Soldier-Up.png")));
            tile[3].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Cyber-Soldier-Down.png")));

            tile[4] = new Tile();
            tile[4].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Medic-Up.png")));
            tile[4].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Medic-Down.png")));

            tile[5] = new Tile();
            tile[5].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Transport-Airplane-Up.png")));
            tile[5].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Transport-Airplane-Down.png")));

            tile[6] = new Tile();
            tile[6].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Airplane-Up.png")));
            tile[6].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Airplane-Down.png")));

            tile[7] = new Tile();
            tile[7].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Vehicle-Up.png")));
            tile[7].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Vehicle-Down.png")));

            tile[8] = new Tile();
            tile[8].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Tank-Up.png")));
            tile[8].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Tank-Down.png")));

            tile[9] = new Tile();
            tile[9].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Armored-Tank-Up.png")));
            tile[9].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Armored-Tank-Down.png")));


        }catch(IOException e){
            e.printStackTrace();
        }

    }
    public void draw(Graphics2D g2) {

        //In Game

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {

                if(gp.currentFrame>30 && mapTileNum[i][j]!=-1){
                    g2.drawImage(tile[mapTileNum[i][j]].idleDown,i,j,gp.tileSize,gp.tileSize,null);

                    for(int a=0; a<10;a++){
                        if(tile[a]!=null) tile[a].isUP=false;
                    }

                }
                else if (mapTileNum[i][j]!=-1){
                    g2.drawImage(tile[mapTileNum[i][j]].idleUp,i,j,gp.tileSize,gp.tileSize,null);
                    for(int a=0; a<10;a++){
                        if(tile[a]!=null) tile[a].isUP=true;
                    }
                }

            }
        }

    }
}
