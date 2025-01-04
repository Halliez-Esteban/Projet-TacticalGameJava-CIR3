package army;

import entity.Entity;
import entity.infantry.*;
import entity.vehicle.*;
import main.GamePanel;
import main.InputsHandler;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class Army {

    GamePanel gp;

    public String armyName = "";
    public Integer armyPoints=0;
    public Integer restingPoints=0;
    public Group groups[]={new Group("Red Faction",2000, new Color(255,0,0,70)),new Group("Green Faction",2000,new Color(0,255,0,70)),new Group("Blue Faction",2000,new Color(0,0,255,70)),new Group("Purple Faction",2000,new Color(160, 0, 162,70))};

    public List<Entity> unitList;
    public Entity mapTiles[][];
    public int mapTileUnitAmount[][];
    public Group mapGroups[][];
    public String mapNames[][];

    public Army(GamePanel gp, InputsHandler inputH){

        this.gp = gp;
        this.unitList = new ArrayList<Entity>();

        mapTiles = new Entity[gp.screenWidth * 5][gp.screenHeight * 5];
        mapTileUnitAmount = new int[gp.screenWidth * 5][gp.screenHeight * 5];
        mapGroups = new Group[gp.screenWidth * 5][gp.screenHeight * 5];
        mapNames= new String[gp.screenWidth * 5][gp.screenHeight * 5];

        for (int i=0;i<gp.screenWidth;i++) {
            for (int j = 0; j < gp.screenHeight; j++) {
                mapTiles[i][j] = null; // -> pas d'unité
                mapTileUnitAmount[i][j] = 0; // Nombre d'unité à cette case
                mapGroups[i][j] = null; //Appartient à un groupe ?
                mapNames[i][j] = ""; //Appartient à un groupe ?
                inputH.leftClicked=false;
            }
        }

        getTileImage();

    }

    public void getTileImage(){
        Soldier soldat = new Soldier();
        unitList.add(soldat);
        RPG_soldier RPGSoldat = new RPG_soldier();
        unitList.add(RPGSoldat);
        Silent_soldier silentsoldat = new Silent_soldier();
        unitList.add(silentsoldat);
        Cyber_soldier cybersoldat = new Cyber_soldier();
        unitList.add(cybersoldat);
        Medic medic = new Medic();
        unitList.add(medic);
        Transport_Airplane avion = new Transport_Airplane();
        unitList.add(avion);
        Assault_Airplane avionAssaut = new Assault_Airplane();
        unitList.add(avionAssaut);
        Assault_Vehicle vehicule = new Assault_Vehicle();
        unitList.add(vehicule);
        Tank tank = new Tank();
        unitList.add(tank);
        Armored_tank armoredTank = new Armored_tank();
        unitList.add(armoredTank);
    }

}
