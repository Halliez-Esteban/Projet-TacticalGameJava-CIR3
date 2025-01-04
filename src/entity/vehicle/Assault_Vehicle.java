package entity.vehicle;

public class Assault_Vehicle extends Vehicle{
    public Assault_Vehicle(){

        setName("Assault-Vehicle");
        setCost(200);
        setHp(500);
        setCapacity(0);
        setDamage(400);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
