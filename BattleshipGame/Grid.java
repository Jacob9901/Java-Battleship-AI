package BattleshipGame;

import java.util.ArrayList;

public class Grid{
    private final ArrayList<ArrayList<Cell>> twoDList;
    private int nRows;
    private int nColumns;

    public Grid(){
        twoDList = new ArrayList<>();
        nColumns = 0;
        nRows = 0;
    }

    public void generateGrid(int columns, int rows){
        for (int i = 0; i < columns; i ++){
            twoDList.add(new ArrayList<>());
            for (int j = 0; j < rows; j++){
                twoDList.get(i).add(new Cell(i,j));
            }
        }
        if (!twoDList.isEmpty()){
            nColumns = twoDList.size();
            nRows = twoDList.get(0).size();
        }
    }

    public int getNRows(){
        return nRows;
    }

    public int getNColumns(){
        return nColumns;
    }
    public ArrayList<ArrayList<Cell>> getTwoDList() {
        return twoDList;
    }
}
