package Ships;



public class BattleShip extends Ship {

    public BattleShip(String playerId){
        super(playerId);
        this.health = 4;
        this.size = 4;
        this.shipClass = "BattleShip";
    }
}
