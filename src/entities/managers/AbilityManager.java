package entities.managers;

import entities.Player;
import entities.PlayerTypeEntity;
import skilltree.*;

import java.util.ArrayList;
import java.util.Arrays;

public class AbilityManager {
    private PlayerTypeEntity entity;
    private ArrayList<Ability> abilities;
    private Ability [] equipedAbiltities;
    public AbilityManager(Player entity){
        this.entity = entity;
        abilities = new ArrayList<>();
        equipedAbiltities = new Ability [5];//man kann 5 Abilties equipen
    }
    public boolean unlock (Ability ability, boolean loading){
        if (abilities.contains(ability)) {
            return false;
        }
        abilities.add(ability);
        if(loading){
            entity.getSkillTree().unlock(ability, true);
        }
        else{
            entity.getSkillTree().unlock(ability, false);
        }
        if(ability.isActiveAbility()){
            equip(ability);
        }

        return true;//feedback
    }
    public void equip(Ability ability) {
        int slot = 0;
        if(ability instanceof Dash){
            slot = 0;
        }
        else if(ability instanceof Heal){
            slot = 1;
        }
        else if(ability instanceof Parry){
            slot = 2;
        } else if (ability instanceof PoisonCloud) {
            slot = 3;
        } else if (ability instanceof Earthquake) {
            slot = 4;
        }
        if (Arrays.asList(equipedAbiltities).contains(ability)) {
            return;//die Ability ist schon in einem anderen slot equiped
        }
        if (!ability.isActiveAbility()) {
            return;//die Ability eine passive Ability
        }
        equipedAbiltities[slot] = ability;

    }
    public void update (){

        for (Ability ability : equipedAbiltities){
            if (ability == null){continue;}
            ability.update();
        }
    }
    public void use(int slot){
        //slot --; //für array
        if (equipedAbiltities [slot] == null){return;}
        equipedAbiltities [slot].use();
    }

}