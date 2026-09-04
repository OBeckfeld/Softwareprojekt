package tools;

import entities.managers.AbilityManager;
import entities.managers.AttackRegistry;
import entities.managers.CollisionManager;
import entities.managers.EntityRegistry;
import inputs.KeyboardInputs;
import main.GamePanel;

import java.awt.*;

public class TileAnimations extends MapLoader{

    /**
     * Erstellt einen neuen MapLoader mit allen benötigten Referenzen zum Laden und Erzeugen einer Map.
     * Speichert Tile-Größe, Registries, Manager, Eingaben und GamePanel für die spätere Map-Erstellung.
     *
     * @param tileSize
     * @param registry
     * @param keyboardInputs
     * @param attackRegistry
     * @param collisionManager
     * @param tileManager
     * @param gamePanel
     * @param abilityManager
     */
    public TileAnimations(int tileSize, EntityRegistry registry, KeyboardInputs keyboardInputs, AttackRegistry attackRegistry, CollisionManager collisionManager, TileManager tileManager, GamePanel gamePanel, AbilityManager abilityManager) {
        super(tileSize, registry, keyboardInputs, attackRegistry, collisionManager, tileManager, gamePanel, abilityManager);
    }

    public void draw(Graphics g){

    }
}










