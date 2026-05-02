package Ships;

public class PatrolBoat extends Ship {
    public PatrolBoat(String playerId){
        super(playerId);
        this.health = 2;
        this.size = 2;
        this.shipClass = "Patrol Boat";
    }
}
