package entity;

import main.GamePanel;
import main.InputsHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TileManager {

    GamePanel gp;
    public List<Tile> tile;
    public int mapTileNum[][];
    public int mapTileUnitAmount[][];
    public int mapGroups[][];
    public String mapNames[][];

    public TileManager(GamePanel gp, InputsHandler inputH){

        this.gp = gp;
        this.tile = new ArrayList<Tile>();

        mapTileNum = new int[gp.screenWidth * 5][gp.screenHeight * 5];
        mapTileUnitAmount = new int[gp.screenWidth * 5][gp.screenHeight * 5];
        mapGroups = new int[gp.screenWidth * 5][gp.screenHeight * 5];
        mapNames= new String[gp.screenWidth * 5][gp.screenHeight * 5];

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {
                mapTileNum[i][j] = -1; // -1 -> pas d'unité
                mapTileUnitAmount[i][j] = 0; // Nombre d'unité à cette case
                mapGroups[i][j] = -1; //Appartient à un groupe ?
                mapNames[i][j] = ""; //Appartient à un groupe ?
                inputH.leftClicked=false;
            }
        }

        getTileImage();

    }

    public void getTileImage(){

        BufferedImage up=null;
        BufferedImage down=null;
        try{

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Soldier_Down.png")));
            tile.add(new Tile(up,down));


            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/RPG-Soldier-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/RPG-Soldier-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Silent-Soldier-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Silent-Soldier-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Cyber-Soldier-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Cyber-Soldier-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Medic-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Medic-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Transport-Airplane-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Transport-Airplane-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Airplane-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Airplane-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Vehicle-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Assault-Vehicle-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Tank-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Tank-Down.png")));
            tile.add(new Tile(up,down));

            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/Armored-Tank-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/Armored-Tank-Down.png")));
            tile.add(new Tile(up,down));

        }catch(IOException e){
            e.printStackTrace();
        }

    }
    public void draw(Graphics2D g2) {

        //In Game

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {

                if(gp.currentFrame>30 && mapTileNum[i][j]!=-1){
                    g2.drawImage(tile.get(mapTileNum[i][j]).idleDown,i,j,gp.tileSize,gp.tileSize,null);

                    for(int a=0; a<tile.size();a++){
                        if(tile.get(a)!=null) tile.get(a).isUP=false;
                    }

                }
                else if (mapTileNum[i][j]!=-1){
                    g2.drawImage(tile.get(mapTileNum[i][j]).idleUp,i,j,gp.tileSize,gp.tileSize,null);
                    for(int a=0; a<tile.size();a++){
                        if(tile.get(a)!=null) tile.get(a).isUP=true;
                    }
                }

                g2.setColor(Color.RED);
                g2.setFont(new Font("Engravers MT", Font.PLAIN, 12));
                if(mapTileUnitAmount[i][j]!=0)g2.drawString(String.valueOf(mapTileUnitAmount[i][j]),i+35,j+45);
                if(mapGroups[i][j]!=-1){
                    g2.setColor(gp.groupColors[mapGroups[i][j]]);
                    g2.fillRect(i,j,gp.tileSize,gp.tileSize);
                }

            }
        }

    }
}
