package BattleshipGame;

import java.util.ArrayList;

public class HitStorageUnit {
    private final String shipType;
    private final ArrayList<Cell> cells;
    private String horizontalOrVertical;

    public HitStorageUnit(String shipType){
        this.cells = new ArrayList<>();
        this.shipType = shipType;
        this.horizontalOrVertical = "";
    }

    public void determineHorV(){ // Assigns an alignment to the HitStorageUnit
        int letterDifference = 0;
        int numberDifference = 0;
        for (int i = 1; i < cells.size(); i++){
            letterDifference += Math.abs(cells.get(i).getLetterCoordinate() - cells.get(i - 1).getLetterCoordinate());
            numberDifference += Math.abs(cells.get(i).getNumberCoordinate() - cells.get(i - 1).getNumberCoordinate());
        }
        if (letterDifference > numberDifference){
            horizontalOrVertical = "Horizontal";
        }
        if (numberDifference > letterDifference){
            horizontalOrVertical = "Vertical";
        }
    }
    public Cell get(int index){
        if (cells.isEmpty()){
            return null;
        }
        return cells.get(index);
    }
    public Cell getLast() {
        if (cells.isEmpty()){
            return null;
        }
        return cells.get(cells.size() - 1);}
    public String getHorizontalOrVertical() { return this.horizontalOrVertical;}
    public String getShipType() { return this.shipType;}
    public void add(Cell cell){ cells.add(cell);}
    public void sort(){
        cells.sort(new CellComparator());
    }
    public int size(){
        return cells.size();
    }
    public ArrayList<Cell> getCells(){
        return this.cells;
    }
}
