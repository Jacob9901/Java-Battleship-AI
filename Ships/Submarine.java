package Ships;


public class Submarine extends Ship {

    public Submarine(String playerId){
        super(playerId);
        this.size = 3;
        this.health = 3;
        this.shipClass = "Submarine";
    }
}
