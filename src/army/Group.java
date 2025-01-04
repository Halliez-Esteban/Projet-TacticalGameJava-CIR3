package army;

import entity.Entity;
import java.util.List;
import java.util.ArrayList;

public class Group {
    private String groupName;
    private ArrayList<Entity> tabEntity;
    private int maxCost;
    private int currentCost;

    public Group(String groupName, int maxCost) {
        this.groupName = groupName;
        this.maxCost = maxCost;
        this.tabEntity = new ArrayList<Entity>();
        this.currentCost = 0;
    }
    //faire les getter et setter
    public String getGroupName() {
        return groupName;
    }

    public ArrayList<Entity> getTabEntity() {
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

    public void setTabEntity(ArrayList<Entity> tabEntity) {
        this.tabEntity = tabEntity;
    }

    public void setMaxCost(int maxCost) {
        this.maxCost = maxCost;
    }

    public void setCurrentCost(int currentCost) {
        this.currentCost = currentCost;
    }

    public void addEntity(Entity entity) {
        if (currentCost + entity.getCost() <= maxCost) {
            tabEntity.add(entity);
            currentCost += entity.getCost();
        }
    }

    public void removeEntity(Entity entity) {
        tabEntity.remove(entity);
        currentCost -= entity.getCost();
    }

    public void removeEntity(int index) {
        Entity entity = tabEntity.get(index);
        tabEntity.remove(index);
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
        for (Entity entity : tabEntity) {
            System.out.println(entity.getName());
        }
    }

    public void displayGroupWithCost() {
        System.out.println("Groupe : " + groupName);
        System.out.println("Coût actuel : " + currentCost + "/" + maxCost);
        System.out.println("Liste des entités :");
        for (Entity entity : tabEntity) {
            System.out.println(entity.getName() + " (" + entity.getCost() + ")");
        }
    }

    public void displayGroupWithStats() {
        System.out.println("Groupe : " + groupName);
        System.out.println("Coût actuel : " + currentCost + "/" + maxCost);
        System.out.println("Liste des entités :");
        for (Entity entity : tabEntity) {
            System.out.println(entity.getName() + " (" + entity.getCost() + ")");
            entity.displayStats();
        }
    }

    
}
