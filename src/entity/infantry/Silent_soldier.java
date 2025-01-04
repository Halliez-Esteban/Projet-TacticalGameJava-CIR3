package entity.infantry;

public class Silent_soldier extends Infantry {
    public Silent_soldier(){

        setName("Silent-Soldier");
        setCost(50);
        setHp(200);
        setDamage(200);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
