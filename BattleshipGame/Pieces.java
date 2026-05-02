package BattleshipGame;

import Ships.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Pieces {
    private final Grid shipGrid;
    private final Grid targetGrid;
    private final HashMap<String, Ship> ships;
    private final List<Peg> whitePegs;
    private final List<Peg> redPegs;
    private final String ownerId;
    public Pieces(int gridSize, String playerId){
        this.ownerId = playerId;
        this.shipGrid = new Grid();
        shipGrid.generateGrid(gridSize,gridSize);
        this.targetGrid = new Grid();
        targetGrid.generateGrid(gridSize,gridSize);
        this.ships = new HashMap<>();
        this.whitePegs = new ArrayList<>();
        this.redPegs = new ArrayList<>();
        generatePegs(gridSize);
        generateShips();
    }
    private void generateShips(){
            ships.put("Battleship",new BattleShip(ownerId));
            ships.put("Carrier",new Carrier(ownerId));
            ships.put("Destroyer",new Destroyer(ownerId));
            ships.put("Submarine",new Submarine(ownerId));
            ships.put("PatrolBoat",new PatrolBoat(ownerId));
    }
    private void generatePegs(int GridSize){
       int numberOfPegs = (int) Math.pow(GridSize,2);
       for (int i = 0; i < numberOfPegs; i++){
           redPegs.add(new RedPeg());
           whitePegs.add(new WhitePeg());
       }
    }

    public Grid getShipGrid() {
        return shipGrid;
    }

    public Grid getTargetGrid() {
        return targetGrid;
    }

    public List<Peg> getWhitePegs() {
        return whitePegs;
    }
    public List<Peg> getRedPegs(){
        return redPegs;
    }

    public HashMap<String,Ship> getShips() {
        return ships;
    }
}
