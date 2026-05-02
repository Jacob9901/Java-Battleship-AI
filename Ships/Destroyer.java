package Ships;



public class Destroyer extends Ship {

    public Destroyer(String playerId){
        super(playerId);
        this.health = 3;
        this.size = 3;
        this.shipClass = "Destroyer";
    }
}
