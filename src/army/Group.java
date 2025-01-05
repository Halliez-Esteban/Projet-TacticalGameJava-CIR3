package army;

import entity.Entity;

import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class Group {
    private String groupName;
    private HashMap<Entity,Integer> tabEntity;
    private int maxCost;
    private int currentCost;
    public Color color;

    public Group(String groupName, int maxCost, Color color) {
        this.groupName = groupName;
        this.maxCost = maxCost;
        this.tabEntity = new HashMap<>();
        this.currentCost = 0;
        this.color = color;
    }
    //faire les getter et setter
    public String getGroupName() {
        return groupName;
    }

    public HashMap<Entity, Integer> getTabEntity() {
        return tabEntity;
    }

    public int getMaxCost() {
        return maxCost;
    }

    public int getCurrentCost() {
        return currentCost;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setTabEntity(HashMap<Entity,Integer> tabEntity) {
        this.tabEntity = tabEntity;
    }

    public void setMaxCost(int maxCost) {
        this.maxCost = maxCost;
    }

    public void setCurrentCost(int currentCost) {
        this.currentCost = currentCost;
    }

    public boolean addEntity(Entity entity) {
        if (currentCost + entity.getCost() <= maxCost) {
            if(!tabEntity.containsKey(entity)){
                tabEntity.put(entity,1);
                currentCost+=entity.getCost();
            }
            else {
                tabEntity.computeIfPresent(entity, (k, v) -> v + 1);
                currentCost += entity.getCost();
            }
            return true;
        }
        return false;
    }

    public void removeEntity(Entity entity) {
        tabEntity.computeIfPresent(entity, (k, v) -> v - 1);
        currentCost -= entity.getCost();
    }

    public void clearGroup() {
        tabEntity.clear();
        currentCost = 0;
    }

    public void displayGroup() {
        System.out.println("Groupe : " + groupName);
        System.out.println("Coût actuel : " + currentCost + "/" + maxCost);
        System.out.println("Liste des entités :");
        for ( Entity key : tabEntity.keySet() ) {
            System.out.println( key.getName() );
        }
    }

    public void displayGroupWithCost() {
        System.out.println("Groupe : " + groupName);
        System.out.println("Coût actuel : " + currentCost + "/" + maxCost);
        System.out.println("Liste des entités :");
        for ( Entity key : tabEntity.keySet() ) {
            System.out.println(key.getName() + " (" + key.getCost() + ")");
        }
    }

    public void displayGroupWithStats() {
        System.out.println(" \n Groupe : " + groupName);
        System.out.println("Coût actuel : " + currentCost + "/" + maxCost);
        System.out.println("Liste des entités :");
        for ( Entity key : tabEntity.keySet() ) {
            System.out.println(tabEntity.get(key) + " X " + key.getName() + " (" + key.getCost() + ")");
            key.displayStats();
        }
        System.out.println(" \n");
    }

    
}
