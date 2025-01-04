package army;

import java.awt.*;

public class TileManager {

    public army.Army army;

    public TileManager(Army armee){
        this.army=armee;
    }

    public void draw(Graphics2D g2) {

        //In Game

        for (int i=0;i<army.gp.screenWidth;i++) {
            for (int j = 0; j < army.gp.screenHeight; j++) {

                if(army.gp.currentFrame>30 && army.mapTiles[i][j]!=null){
                    g2.drawImage(army.mapTiles[i][j].getSprite()[1], i,j,army.gp.tileSize,army.gp.tileSize,null);

                    army.mapTiles[i][j].setIsUp(false);

                }
                else if (army.mapTiles[i][j]!=null){
                    g2.drawImage(army.mapTiles[i][j].getSprite()[0],i,j,army.gp.tileSize,army.gp.tileSize,null);

                    army.mapTiles[i][j].setIsUp(true);
                }

                g2.setColor(Color.RED);
                g2.setFont(new Font("Engravers MT", Font.PLAIN, 12));
                if(army.mapTileUnitAmount[i][j]!=0)g2.drawString(String.valueOf(army.mapTileUnitAmount[i][j]),i+35,j+45);
                if(army.mapGroups[i][j]!=null){
                    g2.setColor(army.mapGroups[i][j].color);
                    g2.fillRect(i,j,army.gp.tileSize,army.gp.tileSize);
                }

            }
        }

    }
}
