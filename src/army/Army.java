package army;
import java.util.ArrayList;

public class Army {
    public String name;
    public String faction;
    public int maxCost;
    public int currentCost;
    public ArrayList<Group> tabGroup;

    public Army(String name, String faction, int maxCost) {
        this.name = name;
        this.faction = faction;
        this.maxCost = maxCost;
        this.tabGroup = new ArrayList<Group>();
        this.currentCost = 0;
        //ajout d'un groupe de base qui sera controllé et ajusté à chaque nouvreau groupe ajouté
        tabGroup.add(new Group("default", maxCost-currentCost));
    }

    public String getName() {
        return name;
    }

    public String getFaction() {
        return faction;
    }

    public int getMaxCost() {
        return maxCost;
    }

    public int getCurrentCost() {
        return currentCost;
    }

    public ArrayList<Group> getTabGroup() {
        return tabGroup;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFaction(String faction) {
        this.faction = faction;
    }

    public void setMaxCost(int maxCost) {
        this.maxCost = maxCost;
    }

    public void setCurrentCost(int currentCost) {
        this.currentCost = currentCost;
    }

    public void setTabGroup(ArrayList<Group> tabGroup) {
        this.tabGroup = tabGroup;
    }

    public void addGroup(Group group) {
        if (currentCost + group.getCurrentCost() <= maxCost) {
            // lower the max cost of the default group to the remaining cost only if the
            // maxcost of the default group is higher than the current cost
            int groupCost = group.getCurrentCost();
            int defaultGroupMaxCost = tabGroup.get(0).getMaxCost();
            if (defaultGroupMaxCost > groupCost) {
            tabGroup.add(group);
            currentCost += groupCost;
            
                tabGroup.get(0).setMaxCost(defaultGroupMaxCost - groupCost);
            }

        }
        else {
            System.out.println("The group can't be added, the cost is too high");
        }
    }

    // Hard remove (remove the group and delete it's units)
    public void removeGroup(Group group) {
        int groupCost = group.getCurrentCost();
        int defaultGroupMaxCost = tabGroup.get(0).getMaxCost();

        tabGroup.remove(group);
        currentCost -= groupCost;

        //give the remaining cost to the default group
        tabGroup.get(0).setMaxCost(defaultGroupMaxCost + groupCost);
    }

    public void removeGroup(int index) {
        Group group = tabGroup.get(index);
        int groupCost = group.getCurrentCost();
        int defaultGroupMaxCost = tabGroup.get(0).getMaxCost();

        tabGroup.remove(index);
        currentCost -= groupCost;

        //give the remaining cost to the default group
        tabGroup.get(0).setMaxCost(defaultGroupMaxCost + groupCost);
        
    }

    //softRemove (remove the group and move it's units to the default group)
    public void softRemoveGroup(Group group) {
        int groupCost = group.getCurrentCost();
        int defaultGroupMaxCost = tabGroup.get(0).getMaxCost();

        for (entity.Entity entity : group.getTabEntity()) {
            tabGroup.get(0).addEntity(entity);
        }
        tabGroup.remove(group);
        currentCost -= groupCost;

        //give the remaining cost to the default group
        tabGroup.get(0).setMaxCost(defaultGroupMaxCost + groupCost);

        



       
    }

    public void softRemoveGroup(int index) {
        Group group = tabGroup.get(index);
        int groupCost = group.getCurrentCost();
        int defaultGroupMaxCost = tabGroup.get(0).getMaxCost();

        for (entity.Entity entity : group.getTabEntity()) {
            tabGroup.get(0).addEntity(entity);
        }
        tabGroup.remove(index);
        currentCost -= groupCost;

        //give the remaining cost to the default group
        tabGroup.get(0).setMaxCost(defaultGroupMaxCost + groupCost);

        
    }



}
