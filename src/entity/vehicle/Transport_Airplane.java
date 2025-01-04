package entity.vehicle;

public class Transport_Airplane extends Vehicle{
    public Transport_Airplane(){

        setName("Transport-Airplane");
        setCost(300);
        setHp(5000);
        setCapacity(25);
        setDamage(0);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
