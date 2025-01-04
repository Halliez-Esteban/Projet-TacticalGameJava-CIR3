package entity;

import java.awt.image.BufferedImage;

public class Tile {

    public BufferedImage idleUp, idleDown;
    public boolean isUP=true;

    public Tile(BufferedImage up, BufferedImage down){
        idleDown=down;
        idleUp=up;
    }

}
