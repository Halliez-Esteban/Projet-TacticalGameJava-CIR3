package entity.infantry;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class Cyber_soldier extends Infantry {
    public Cyber_soldier(){

        setName("Cyber-Soldier");
        setCost(20);
        setHp(2000);
        setDamage(200);
        setSprite();
    }
    @Override
    public boolean getIsUp() {
        return isUp();
    }
}
