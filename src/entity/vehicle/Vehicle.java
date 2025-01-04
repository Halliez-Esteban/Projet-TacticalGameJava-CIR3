package entity.vehicle;

import entity.Entity;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public abstract class Vehicle implements Entity {
    private String name;
    private int cost;
    private int Hp;
    private int damage;
    private BufferedImage[] sprite;
    private int capacity;
    public boolean isUp;


    @Override
    public int getCost() {
        return cost;
    }
    @Override
    public int getDamage() {
        return damage;
    }
    @Override
    public int getHp() {
        return Hp;
    }
    @Override
    public String getName() {
        return name;
    }
    @Override
    public BufferedImage[] getSprite() {
        return sprite;
    }
    @Override
    public void setCost(int cost) {
        this.cost = cost;
    }
    @Override
    public void setDamage(int damage) {
        this.damage = damage;
    }
    @Override
    public void setHp(int hp) {
        this.Hp = hp;
    }
    @Override
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public void setSprite() {

        BufferedImage up =null;
        BufferedImage down =null;
        try {
            up = ImageIO.read((getClass().getResourceAsStream("/Sprites/"+this.name+"-Up.png")));
            down = ImageIO.read((getClass().getResourceAsStream("/Sprites/"+this.name+"-Down.png")));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        this.sprite = new BufferedImage[]{up, down};

    }

    public boolean isUp() {
        return isUp;
    }

    public void setIsUp(boolean isUp){this.isUp=isUp;}

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void displayStats() {
        System.out.println("Name: " + name);
        System.out.println("Cost: " + cost);
        System.out.println("HP: " + Hp);
        System.out.println("Damage: " + damage);
        System.out.println("Sprite: " + sprite);
        System.out.println("Capacity: " + capacity);
    }
}
