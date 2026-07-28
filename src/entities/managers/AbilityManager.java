package entities.managers;

import entities.Player;
import entities.PlayerTypeEntity;
import skilltree.Ability;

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

        return true;//feedback
    }
    public void equip(Ability ability) {
        int slot = 0;
        for (int i = 0; i < equipedAbiltities.length; i++) {//für array
            if (equipedAbiltities[i] == null) {
                slot = i;
                break;
            }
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
        slot --; //für array
        if (equipedAbiltities [slot] == null){return;}
        equipedAbiltities [slot].use();
    }

}