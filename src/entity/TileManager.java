package entity;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;

public class TileManager {

    GamePanel gp;
    Tile[] tile;
    public int mapTileNum[][];

    public TileManager(GamePanel gp){

        this.gp = gp;
        tile = new Tile[10];

        mapTileNum = new int[gp.screenWidth * 5][gp.screenHeight * 5];

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {
                mapTileNum[i][j] = -1;
            }
        }

        getTileImage();

    }

    public void getTileImage(){

        try{

            tile[0] = new Tile();
            tile[0].idleUp = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier-Up.png")));
            tile[0].idleDown = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier_Down.png")));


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
                    tile[0].isUP=false;
                }
                else if (mapTileNum[i][j]!=-1){
                    g2.drawImage(tile[mapTileNum[i][j]].idleUp,i,j,gp.tileSize,gp.tileSize,null);
                    tile[0].isUP=true;
                }

            }
        }

    }
}
