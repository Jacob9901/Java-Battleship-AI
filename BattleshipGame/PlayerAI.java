package BattleshipGame;

import Ships.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PlayerAI extends Player{
    Random random;
    HitStorage recentHits;
    Pieces calculationPieces;
    int gridSize;
    AIShipPlacementBuilder shipPlacementBuilder;
    public PlayerAI(int gridSize, int playerNumber, Pieces humanPlayerPieces){
        super(gridSize, playerNumber);
        setHuman(false);
        random = new Random();
        recentHits = new HitStorage();
        calculationPieces = humanPlayerPieces;
        this.gridSize = getPlayerPieces().getShipGrid().getNColumns();
        shipPlacementBuilder = new AIShipPlacementBuilder(getPlayerPieces());
    }
    public List<Cell> placementPhase(Ship shipType){
        return shipPlacementBuilder.buildList(shipType);
    }
    public Cell attackPhase(){ //
        Cell outputCell = generateRandomValidTargetCell();
        boolean decisionMade = false;
        boolean sizeOneFlag;
        boolean sizeTwoPlusFlag;
        if (recentHits.getLastShipHitType() != null) {
            if (!calculationPieces.getShips().get(recentHits.getLastShipHitType()).getStatus()) {
                recentHits.removeList(recentHits.getLastShipHitType());
                recentHits.setLastShipHitType(null);
            }
        }
        recentHits.sort();
        while (!decisionMade){
            if (!recentHits.isEmpty()) {
                if (recentHits.get(0).size() > 1) {
                    do {
                        outputCell = generateAdjacentCell();
                        sizeTwoPlusFlag = getPlayerPieces().getTargetGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).hasPeg();
                    } while (sizeTwoPlusFlag);
                    if (confirmPlayerShipPresence(outputCell)) {
                        recentHits.add(outputCell, calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
                        recentHits.determineHorV();
                        recentHits.setLastShipHitType(calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
                    }
                    decisionMade = true;
                }
                if (recentHits.get(0).size() == 1) {
                    do {
                        outputCell = generateAdjacentCell(recentHits.get(0).get(0));
                        sizeOneFlag = getPlayerPieces().getTargetGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).hasPeg();
                    } while (sizeOneFlag);
                    if (confirmPlayerShipPresence(outputCell)) {
                        recentHits.add(outputCell, calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
                        recentHits.determineHorV();
                        recentHits.setLastShipHitType(calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
                    }
                    decisionMade = true;
                }
            }
            if (recentHits.isEmpty()) {
               if (confirmPlayerShipPresence(outputCell)){
                   recentHits.add(outputCell,calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
                   recentHits.setLastShipHitType(calculationPieces.getShipGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).getShipTypeOnCell());
               }
               decisionMade = true;
            }
        }
        return outputCell;
    }
    private boolean confirmPlayerShipPresence(Cell toBeConfirmed){
        return calculationPieces.getShipGrid().getTwoDList().get(toBeConfirmed.getLetterCoordinate()).get(toBeConfirmed.getNumberCoordinate()).hasShip();
    }
    private Cell generateRandomCell(){
       return new Cell(random.nextInt(0,gridSize), random.nextInt(0,gridSize));
    }
    private Cell generateRandomValidTargetCell() {
        Cell outputCell;
        do {
            outputCell = generateRandomCell();
        } while (getPlayerPieces().getTargetGrid().getTwoDList().get(outputCell.getLetterCoordinate()).get(outputCell.getNumberCoordinate()).hasPeg());
        return outputCell;
    }
    private Cell generateAdjacentCell(Cell inputCell){
        int letterCoordinate = inputCell.getLetterCoordinate();
        int numberCoordinate = inputCell.getNumberCoordinate();
        int decideAdjustmentAxis = random.nextInt(2);
        int decideRightOrLeft = random.nextInt(2);
        int decideUpOrDown = random.nextInt(2);

        if(letterCoordinate == 0){
            decideRightOrLeft = 0;
        }
        if(letterCoordinate == gridSize - 1){
            decideRightOrLeft = 1;
        }
        if(numberCoordinate == 0){
            decideUpOrDown = 0;
        }
        if(numberCoordinate == gridSize - 1){
            decideUpOrDown = 1;
        }

        if (decideAdjustmentAxis == 0){
            if (decideUpOrDown == 0){
                numberCoordinate++;
            }
            if (decideUpOrDown == 1){
                numberCoordinate--;
            }
        }
        if (decideAdjustmentAxis == 1){
            if (decideRightOrLeft == 0){
                letterCoordinate++;
            }
            if (decideRightOrLeft == 1){
                letterCoordinate--;
            }
        }
        return new Cell(letterCoordinate,numberCoordinate);
    }
    private Cell generateAdjacentCell(){
        List<Cell> outputList;
        Cell failsafeCell;
        int pickHeadOrTail = random.nextInt(2);
        if (pickHeadOrTail == 0){
            Cell inputCell = recentHits.get(0).get(0);
            outputList = generateAdjacentCellHelper(inputCell);
            if (!outputList.isEmpty()){
                return outputList.get(0);
            } if (outputList.isEmpty()) {
                inputCell = recentHits.get(0).getLast();
                System.out.println(inputCell.toString());
                outputList = generateAdjacentCellHelper(inputCell);
                if (!outputList.isEmpty()){
                    return outputList.get(0);
                } else {
                    failsafeCell = generateRandomValidTargetCell();
                    return failsafeCell;
                }
            }
        }
        if (pickHeadOrTail == 1) {
            Cell inputCell = recentHits.get(0).getLast();
            //System.out.println(inputCell.toString());
            outputList = generateAdjacentCellHelper(inputCell);
            if (!outputList.isEmpty()){
                return outputList.get(0);
            } if (outputList.isEmpty()) {
                inputCell = recentHits.get(0).get(0);
                System.out.println(inputCell.toString());
                outputList = generateAdjacentCellHelper(inputCell);
                if (!outputList.isEmpty()){
                    return outputList.get(0);
                } else {
                    failsafeCell = generateRandomValidTargetCell();
                    return failsafeCell;
                }
            }
        }
        failsafeCell = generateRandomValidTargetCell();
        return failsafeCell;
    }
    private List<Cell> generateAdjacentCellHelper(Cell inputCell){ // returns a list of potential targets for the generateAdjacentCell() method
        int letterCoordinate = inputCell.getLetterCoordinate();
        int numberCoordinate = inputCell.getNumberCoordinate();
        String shipType = calculationPieces.getShipGrid().getTwoDList().get(letterCoordinate).get(numberCoordinate).getShipTypeOnCell();
        List<Cell> markedForDeletion = new ArrayList<>();
        List<Cell> methodList = new ArrayList<>();
        recentHits.determineHorV();
        if (recentHits.getHorizontalOrVertical(shipType).equals("Horizontal")) {
            methodList.add(new Cell(letterCoordinate - 1, numberCoordinate));
            methodList.add(new Cell(letterCoordinate + 1, numberCoordinate));
        }
        if (recentHits.getHorizontalOrVertical(shipType).equals("Vertical")){
            methodList.add(new Cell(letterCoordinate,numberCoordinate - 1));
            methodList.add(new Cell(letterCoordinate, numberCoordinate + 1));
        }
        methodList.removeIf(cell -> cell.getNumberCoordinate() < 0 || cell.getLetterCoordinate() < 0);
        methodList.removeIf(cell -> cell.getNumberCoordinate() >= gridSize || cell.getLetterCoordinate() >= gridSize);
        for (Cell cell: methodList){
            int cellLetterCoordinate = cell.getLetterCoordinate();
            int cellNumberCoordinate = cell.getNumberCoordinate();
            if (getPlayerPieces().getTargetGrid().getTwoDList().get(cellLetterCoordinate).get(cellNumberCoordinate).hasPeg()){
                markedForDeletion.add(cell);
            }
        }
        methodList.removeAll(markedForDeletion);
        return methodList;
    }

}

