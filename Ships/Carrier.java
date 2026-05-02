package Ships;



public class Carrier extends Ship {

    public Carrier(String playerId){
        super(playerId);
        this.health = 5;
        this.size = 5;
        this.shipClass = "Carrier";
    }
}
