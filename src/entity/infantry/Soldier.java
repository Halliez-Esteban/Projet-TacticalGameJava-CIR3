package entity.infantry;

public class Soldier extends Infantry{
    public Soldier(){

        setName("Soldier");
        setCost(10);
        setHp(400);
        setDamage(100);
        setSprite();
    }

    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
