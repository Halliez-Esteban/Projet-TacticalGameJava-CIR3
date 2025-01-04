package entity.vehicle;

import entity.Entity;

public abstract class Vehicle implements Entity {
    private String name;
    private int cost;
    private int Hp;
    private int damage;
    private String sprite;
    private int capacity;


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
    public String getSprite() {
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
    public void setSprite(String sprite) {
        this.sprite = sprite;
    }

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
