package entity.vehicle;

public class Assault_Airplane extends Vehicle{
    public Assault_Airplane(){
        setName("Assault-Airplane");
        setCost(500);
        setHp(1000);
        setCapacity(0);
        setDamage(1000);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
