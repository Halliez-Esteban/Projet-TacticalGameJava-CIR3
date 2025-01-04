package entity;

//Classe parent de toutes les unités

import java.awt.*;
import java.awt.image.BufferedImage;

public interface Entity {
    public int getCost();

    public int getDamage();

    public int getHp();

    public String getName();

    public BufferedImage[] getSprite();

    public void setCost(int cost);

    public void setDamage(int damage);

    public void setHp(int hp);

    public void setName(String name);

    public void setSprite();

    public void displayStats();

    public void setIsUp(boolean isUp);

    public boolean getIsUp();

}
