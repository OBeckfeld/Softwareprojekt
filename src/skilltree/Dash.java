package skilltree;

import entities.Player;
import entities.components.MovementComponent;
import main.GamePanel;

import java.awt.image.BufferedImage;

public class Dash extends Ability {
    public Dash(Player owner, int x, int y, BufferedImage icon, GamePanel gamePanel, SkillTree skillTree){
        super(owner, x, y, icon, gamePanel, skillTree);
        cost = 4;
        cooldown = 1500; //in Millisekunden
        duration = 100; //in Millisekunden
    }
    @Override
    public String getDescription(){ return "Leertaste drücken: (e) Schnelle Bewegung nach vorne";}
    @Override
    public void unlock(){ unlocked = true;}

    @Override
    public boolean use(){
        if (!super.use()){ return false; } //offcooldown check
        return true;
    }

    @Override
    public void effect() {
        int dir = owner.getDirection();
        double force = 7;
        if (dir == owner.NORTH ){
            owner.move(0, -force);
        }
        if (dir == owner.EAST ){
            owner.move(force, 0);
        }
        if (dir == owner.SOUTH ){
            owner.move(0, force);
        }
        if (dir == owner.WEST ){
            owner.move(-force, 0);
        }
    }
    public void end(){}
}