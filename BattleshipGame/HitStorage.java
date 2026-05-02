package BattleshipGame;

import java.util.ArrayList;

public class HitStorage{
    private String horizontalOrVertical;
    private String lastShipHitType;
    private final ArrayList<HitStorageUnit> storage;

    public HitStorage(){
        storage = new ArrayList<>();
        horizontalOrVertical = "";
    }
    public String getHorizontalOrVertical(String shipType){
        for (HitStorageUnit i: storage){
            if (i.getShipType().equals(shipType)){
                this.horizontalOrVertical = i.getHorizontalOrVertical();
            }
        }
        return horizontalOrVertical;
    }
    public void determineHorV(){ // Used to make all HitStorageUnits choose an alignment for their cells
        for (HitStorageUnit i: storage){
            i.determineHorV();
        }
    }
    public boolean isEmpty(){
        return storage.isEmpty();
    }
    public void add(Cell toBeAdded, String lastShipHitType) {
        int counter = 0;
        if (storage.isEmpty()) {
            storage.add(new HitStorageUnit(lastShipHitType));
        }
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getShipType().equals(lastShipHitType)) {
                storage.get(i).add(toBeAdded);
            } else {
                counter++;
            }
        }
        if (counter == storage.size() && counter != 0){
            storage.add(new HitStorageUnit(lastShipHitType));
            storage.get(storage.size() - 1).add(toBeAdded);
        }
    }
    public int size(){
                return storage.size();
    }
    public HitStorageUnit get(int index){
                return storage.get(index);
    }
    public void removeList(String shipType){
        ArrayList<HitStorageUnit> markForRemoval = new ArrayList<>();
        for (HitStorageUnit i: storage){
            if (i.getShipType().equals(shipType)){
                markForRemoval.add(i);
            }
        }
        storage.removeAll(markForRemoval);
        markForRemoval.clear();
    }
    public void clear(){
                storage.clear();
    }
    public ArrayList<HitStorageUnit> getStorage(){
                return storage;
    }
    public void setLastShipHitType(String lastShipHitType){
                this.lastShipHitType = lastShipHitType;
    }
    public String getLastShipHitType(){
                return lastShipHitType;
    }
    public void sort(){
        for (HitStorageUnit i: storage){
            i.sort();
        }
    }
}