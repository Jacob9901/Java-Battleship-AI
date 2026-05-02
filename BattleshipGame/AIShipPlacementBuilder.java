package BattleshipGame;

import Ships.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class AIShipPlacementBuilder { // Class to choose locations for the owner of the pieces passed into the constructor
    private final Pieces pieces;
    private final List<String> directions;
    private final Random random;
    final int gridSize;
    public AIShipPlacementBuilder(Pieces pieces){
        this.pieces = pieces;
        this.random = new Random();
        this.gridSize = this.pieces.getShipGrid().getNColumns();
        this.directions = new ArrayList<>();
        directions.add("Left");
        directions.add("Right");
        directions.add("Up");
        directions.add("Down");
    }
    public List<Cell> buildList(Ship shipType){ // Returns a list of adjacent cells that are unoccupied on the owner's ship placement board
        boolean building = true;
        LinkedList<Cell> cellList = new LinkedList<>();
        cellList.push(generateRandomValidPlacementCell());
        directions.clear();
        directions.add("Left");
        directions.add("Right");
        directions.add("Up");
        directions.add("Down");
        String placementDirection = directions.remove(random.nextInt(directions.size()));
        while (building){
            if (cellList.peekFirst() == null){
                cellList.addFirst(generateRandomValidPlacementCell());
            }

            Cell lastCell = generateCellInTargetDirection(cellList.get(cellList.size() - 1),placementDirection);
            if (isDirectionValid(lastCell) && checkCellAdjacency(cellList.get(cellList.size() - 1),lastCell)){
                cellList.addLast(lastCell);
            }
            if (!isDirectionValid(lastCell)){
                if (directions.isEmpty()){
                    cellList.clear();
                    cellList.addFirst(generateRandomValidPlacementCell());
                    directions.add("Left");
                    directions.add("Right");
                    directions.add("Up");
                    directions.add("Down");
                }else for (int i = 0; i < cellList.size(); i++){
                    cellList.removeFirst();
                }
                if (directions.isEmpty()){
                    directions.add("Left");
                    directions.add("Right");
                    directions.add("Up");
                    directions.add("Down");
                }
                placementDirection = directions.remove(random.nextInt(0,directions.size()));
            }
            if (cellList.size() == shipType.getSize()){
                building = false;
            }
        }
        return new ArrayList<>(cellList);
    }
    private Cell generateRandomCell(){ // Generates a cell on any random location without any checks
        return new Cell(random.nextInt(gridSize), random.nextInt(gridSize));
    }
    private Cell generateRandomValidPlacementCell(){ // Generates a random unoccupied cell
        Cell outputCell;
        do {
            outputCell = generateRandomCell();
        } while(pieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).hasShip());
        return outputCell;
    }
    private Cell generateCellInTargetDirection(Cell inputCell,String direction){ // Generates a cell in the direction given by the direction parameter
        int letterCoordinate = inputCell.getLetterCoordinate();
        int numberCoordinate = inputCell.getNumberCoordinate();
        if (direction.equals("Left")){
            letterCoordinate -= 1;
        }
        if (direction.equals("Right")){
            letterCoordinate += 1;
        }
        if (direction.equals("Up")){
            numberCoordinate -= 1;
        } if(direction.equals("Down")) {
            numberCoordinate += 1;
        }
        return new Cell(letterCoordinate,numberCoordinate);
    }
    private boolean isDirectionValid(Cell inputCell){ // A check to see if there is space on the pieces owner's ship board
        if (inputCell.getLetterCoordinate() < 0 || inputCell.getLetterCoordinate() >= gridSize){
            return false;
        }
        if (inputCell.getNumberCoordinate() < 0 || inputCell.getNumberCoordinate() >= gridSize){
            return false;
        }
        return !pieces.getShipGrid().getTwoDList().get(inputCell.getLetterCoordinate()).get(inputCell.getNumberCoordinate()).hasShip();
    }
    private boolean checkCellAdjacency(Cell cell1, Cell cell2){ // Compares cell ids to check if two cells are adjacent to each other on a grid
        if (cell1.getLetterCoordinate() - cell2.getLetterCoordinate() <= 1 &&
                cell1.getLetterCoordinate() - cell2.getLetterCoordinate() >= -1 ){
            return cell1.getNumberCoordinate() - cell2.getNumberCoordinate() <= 1 && cell1.getNumberCoordinate() - cell2.getNumberCoordinate() >= -1;
        }
        return false;
    }
}
