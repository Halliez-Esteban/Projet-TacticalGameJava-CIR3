package entity.infantry;

public class RPG_soldier extends Infantry{
    public RPG_soldier(){

        setName("RPG-Soldier");
        setCost(40);
        setHp(300);
        setDamage(400);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
