package Ships;



import BattleshipGame.Cell;

import java.util.List;

public abstract class Ship {
    protected int size;
    protected List<Cell>  location;
    protected int health;
    protected boolean status = true;
    protected final String ownerId;
    protected String shipClass;
    protected boolean isPlaced;

    public Ship(String playerId){
        ownerId = playerId;
        isPlaced = false;
    }

    public void setLocation(List<Cell> attemptedPlacement){
        isPlaced = true;
        this.location = attemptedPlacement;
    }

    public String getOwnerId(){
        return ownerId;
    }
    public void damageShip() {
        if (health == 1){
            health--;
            status = false;
        }
        if (health > 1) {
            health--;
        }
    }
    public int getSize(){
        return this.size;
    }

    public boolean getStatus() {
        return status;
    }

    public int getHealth() {
        return health;
    }

    public List<Cell> getLocation() {
        return location;
    }
    public String getShipClass(){
        return shipClass;
    }
    public boolean isPlaced(){
        return isPlaced;
    }
}
