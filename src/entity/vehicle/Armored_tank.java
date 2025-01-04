package entity.vehicle;

public class Armored_tank extends Vehicle{
    public Armored_tank(){

        setName("Armored-Tank");
        setCost(150);
        setHp(5000);
        setCapacity(0);
        setDamage(500);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }

}
