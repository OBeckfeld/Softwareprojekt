package skilltree;

import entities.Player;
import entities.components.MovementComponent;
import main.GamePanel;

import java.awt.image.BufferedImage;

public class Heal extends Ability {
    public Heal(Player owner, int x, int y, BufferedImage icon, GamePanel gamePanel, SkillTree skillTree){
        super(owner, x, y, icon, gamePanel, skillTree);
        cost = 12;
        cooldown = 8000; //in Millisekunden
        duration = 1; //in Millisekunden

    }
    @Override
    public String getDescription(){ return "R Drücken: (e) Heile 15 Lebenspunkte";}
    @Override
    public void unlock(){
        unlocked = true;


    }

    @Override
    public boolean use(){
        if (!super.use()){ return false; } //offcooldown check
        owner.gainLife(15);
        return true;
    }

    @Override
    public void effect() {
    }

    public void end(){}

}