package entity.infantry;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class Medic extends Infantry{
    public Medic(){

        setName("Medic");
        setCost(10);
        setHp(100);
        setDamage(0);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
