package BattleshipGame;

import java.util.Comparator;

public class CellComparator implements Comparator<Cell> { // A comparator for ordering cells based on their id
    @Override
    public int compare(Cell o1, Cell o2) {
        return o1.getId().compareTo(o2.getId());
    }
}
