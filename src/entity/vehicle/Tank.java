package entity.vehicle;

public class Tank extends Vehicle{
    public Tank(){

        setName("Tank");
        setCost(75);
        setHp(2500);
        setCapacity(0);
        setDamage(100);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
