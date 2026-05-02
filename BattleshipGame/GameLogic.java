package BattleshipGame;

import Ships.Ship;

import java.util.ArrayList;
import java.util.List;

public class GameLogic{
    private Player[] players;
    private final MessageGrabber messageGrabber;
    private int placementCount;
    private boolean gameStatus;
    private Cell lastTargetCell;
    private Cell lastAITargetCell;
    private List<Cell> lastPlacedShip;
    private String lastPlacedShipType;

    public GameLogic(MessageGrabber messageGrabber, int numberOfPlayer, int gridSize){
        this.messageGrabber = messageGrabber;
        generatePlayerList(numberOfPlayer,gridSize);
        placementCount = 0;
        gameStatus = true;
    }
    public boolean isShipAlreadyPlaced(String shipClass){
        return players[0].getPlayerPieces().getShips().get(shipClass).isPlaced();
    }
    public boolean setupPhase(String shipClass, String placement){
        try {
            lastPlacedShipType = shipClass;
            List<Cell> convertedScannerOutput = convertScannerOutputToCellArray(placement,players[0].getPlayerPieces().getShipGrid(),players[0].getPlayerPieces().getShips().get(shipClass));
            lastPlacedShip = convertedScannerOutput;
            placeShip(players[0],convertedScannerOutput,shipClass);
            PlayerAI playerAI = (PlayerAI) players[1];
            List <Cell> aiShip = playerAI.placementPhase(playerAI.getPlayerPieces().getShips().get(shipClass));
            placeShip(playerAI, aiShip,shipClass);
        }catch (InvalidPlacementException ipe) {
        messageGrabber.sendErrorStatement(ipe.getMessage() + "\nPlease try again.");
        return false;
    }
        messageGrabber.sendHistoryStatement(shipClass + " placed.");
        placementCount++;
        return true;
    }
    public boolean mainPhase(String target){
        try{
            Cell convertedScannerOutput = convertScannerOutputToCell(target,players[0].getPlayerPieces().getShipGrid());
            fireAtCell(players[0], convertedScannerOutput);
            lastTargetCell = players[0].getPlayerPieces().getTargetGrid().getTwoDList().get(convertedScannerOutput.getLetterCoordinate()).get(convertedScannerOutput.getNumberCoordinate());
            PlayerAI playerAI = (PlayerAI) players[1];
            Cell targetCell = playerAI.attackPhase();
            fireAtCell(playerAI, targetCell);
            lastAITargetCell = players[1].getPlayerPieces().getTargetGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate());
        } catch (PegAlreadyPresentException | InvalidTargetLocationException e) {
            messageGrabber.sendErrorStatement(e.getMessage());
            return false;
        }
        return true;
    }
    private void placeShip(Player player, List<Cell> cells, String shipKey)  throws InvalidPlacementException{
        if (!validateShipPlacement(player.getPlayerPieces().getShipGrid(), player.getPlayerPieces().getShips().get(shipKey), cells)){
            throw new InvalidPlacementException("Invalid ship placement coordinate list!");
        }
        player.getPlayerPieces().getShips().get(shipKey).setLocation(cells);
        for (Cell cell: cells){
            player.getPlayerPieces().getShipGrid().getTwoDList().get(cell.getLetterCoordinate()).get(cell.getNumberCoordinate()).registerShip(shipKey);
        }
    }
    private void fireAtCell(Player attackingPlayer, Cell targetCell) throws PegAlreadyPresentException{ // Returns true when attackingPlayer hits a ship and false on a  miss
        if (attackingPlayer.getPlayerPieces().getTargetGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate()).hasPeg()){
            throw new PegAlreadyPresentException("Cannot target a cell you have previously attacked!");
        }
        Player targetPlayer = targetPlayer(attackingPlayer);
        String targetShip = targetPlayer.getPlayerPieces().getShipGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate()).getShipTypeOnCell(); // Place peg on attacking players hit grid
        if (targetPlayer.getPlayerPieces().getShipGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate()).hasShip()) {
            if (attackingPlayer.isHuman()){
                messageGrabber.sendHistoryStatement("Hit confirmed at coordinate " + targetCell.getId());
            } else {
                messageGrabber.sendHistoryStatement("AI player hit confirmed at coordinate " + targetCell.getId());
            }
            damageShip(targetPlayer.getPlayerPieces().getShips().get(targetShip));
            attackingPlayer.getPlayerPieces().getTargetGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate()).registerPeg(attackingPlayer.getPlayerPieces().getRedPegs().remove(0));
        } else {
            attackingPlayer.getPlayerPieces().getTargetGrid().getTwoDList().get(targetCell.getLetterCoordinate()).get(targetCell.getNumberCoordinate()).registerPeg(attackingPlayer.getPlayerPieces().getWhitePegs().remove(0));
        }
        if (attackingPlayer.isHuman()){
            messageGrabber.sendHistoryStatement("Miss recorded at coordinate " + targetCell.getId());
        } else {
            messageGrabber.sendHistoryStatement("AI player miss recorded at coordinate " + targetCell.getId());
        }
    }
    private void damageShip(Ship ship){
        ship.damageShip();
        if (!ship.getStatus()){
            String playerId = ship.getOwnerId();
            Player owner;
            for (Player p: players){
                if (p.getPlayerId().equals(playerId)){
                    owner = p;
                    messageGrabber.sendHistoryStatement(ship.getShipClass() + " from player number: " + (owner.getPlayerNumber() + 1) +" sunk!");
                    owner.takeDamage();
                }
            }
        }
    }

    private void checkForWinner(){
        int playerCount = players.length;
        Player selectedPlayer;
        int inactivePlayerCount = 0;
        for (Player p: players){
            if (!p.getStatus()){
                inactivePlayerCount++;
            }
            if (inactivePlayerCount == playerCount - 1){
                for (Player p1: players){
                    if (p1.getStatus()){
                        selectedPlayer = p1;
                        messageGrabber.sendHistoryStatement("Game Over!" + " Player " + (selectedPlayer.getPlayerNumber()+1) + " wins.");
                        gameStatus = false;
                    }
                }
            }
        }
    }
    private Player targetPlayer(Player attackingPlayer){
        return players[Math.abs(attackingPlayer.getPlayerNumber() - 1)];
    }
    private boolean validateShipPlacement(Grid grid, Ship ship, List<Cell> cells){
        if (cells.size() != ship.getSize()){ // checks to see if list of attempted cell placement is equivalent to the size of the ship being placed
            return false;
        }
        for (int i = 0; i < cells.size(); i++){
            if (cells.get(i).getLetterCoordinate() < 0 ||  cells.get(i).getLetterCoordinate() > grid.getNRows()){ // Checks if cell in attempted placement is on board in horizontal direction
                return false;
            }
            if (cells.get(i).getNumberCoordinate() < 0 || cells.get(i).getNumberCoordinate() > grid.getNColumns()){ // Checks if cell in attempted placement is on board in vertical direction
                return false;
            }
            if (grid.getTwoDList().get(cells.get(i).getLetterCoordinate()).get(cells.get(i).getNumberCoordinate()).hasShip()){ // Checks if cell in attempted placement is empty/filled on grid
                return false;
            }
            if (i == 0){ // Special check to see if cell at beginning of list is adjacent to the next cell on the list
                if (!checkCellAdjacency(cells.get(i),cells.get(i+1))){
                    return false;
                }
            }
            if (i > 0 && i < cells.size() - 1){  // Check to see if cell is adjacent to neighboring cells on list
                if (!checkCellAdjacency(cells.get(i),cells.get(i-1)) || !checkCellAdjacency(cells.get(i),cells.get(i+1))){
                    return false;
                }
            }
            if (i > 0 && i < cells.size()){  // Check to see if cell is adjacent to neighboring cells on list
                if (!checkCellAdjacency(cells.get(i),cells.get(i-1))){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean checkCellAdjacency(Cell cell1, Cell cell2){ // Compares cell ids to check if two cells are adjacent to each other on a grid
       if (cell1.getLetterCoordinate() - cell2.getLetterCoordinate() <= 1 &&
              cell1.getLetterCoordinate() - cell2.getLetterCoordinate() >= -1 ){
           return cell1.getNumberCoordinate() - cell2.getNumberCoordinate() <= 1 && cell1.getNumberCoordinate() - cell2.getNumberCoordinate() >= -1;
       }
       return false;
    }

    private List<Cell> convertScannerOutputToCellArray(String scannerOutput, Grid grid, Ship shipType) throws InvalidPlacementException{ // either use arrays or break string into parts and identify cells by their ids
        validateShipLocationStringFormat(scannerOutput, shipType);
        List<Cell> cellList = new ArrayList<>();
        String[] stringArray = scannerOutput.split(" ");
        for (String currentString: stringArray){
            currentString =currentString.replaceAll(" ","");
            if (currentString.length() == 3){
                int letterCoordinate = ConvertCharToIntCoordinate.convert(currentString.charAt(0));
                int numberCoordinate = Integer.parseInt(currentString,1,3,10) - 1;
                cellList.add(grid.getTwoDList().get(letterCoordinate).get(numberCoordinate));
            }
            if (currentString.length() == 2){
                int letterCoordinate = ConvertCharToIntCoordinate.convert(currentString.charAt(0));
                int numberCoordinate = Integer.parseInt(currentString,1,2,10) - 1;
                cellList.add(grid.getTwoDList().get(letterCoordinate).get(numberCoordinate));
            }

        }
        return cellList;
    }
    private Cell convertScannerOutputToCell(String scannerOutput, Grid grid) throws InvalidTargetLocationException{
        int gridSize = players[0].getPlayerPieces().getShipGrid().getNRows();
        if (scannerOutput.length() > 3 || scannerOutput.length() < 2){
            throw new InvalidTargetLocationException("Target location should be only a letter coordinate followed by a number coordinate.");
        }
        String str = scannerOutput.substring(0,1);
        String str2 = scannerOutput.substring(1,2);
        if (scannerOutput.length() == 3){
            String str3 = scannerOutput.substring(2,3);
            if (!str3.chars().allMatch(Character::isDigit)){
                throw new InvalidTargetLocationException("Target location should end with a valid digit from 1 to " + grid.getNRows());
            }
            str2 = str2 + str3;
        }
        if (!str.chars().allMatch(Character::isLetter)){
            throw new InvalidTargetLocationException(String.format("Target location should begin with a valid letter from %c to %c",ConvertLetterCoordinateIntToChar.convert(0),ConvertLetterCoordinateIntToChar.convert(grid.getNRows())));
        }
        if (!str2.chars().allMatch(Character::isDigit)){
            throw new InvalidTargetLocationException(String.format("Target location should end with a valid digit from 1 to %d",grid.getNRows()));
        }
        int checkLetterCoordinate = ConvertCharToIntCoordinate.convert(str.charAt(0));
        if (checkLetterCoordinate < 0 || checkLetterCoordinate >= gridSize){
            throw new InvalidTargetLocationException(String.format("Target locations should begin with a valid letter from %c to %c",ConvertLetterCoordinateIntToChar.convert(0),ConvertLetterCoordinateIntToChar.convert(gridSize - 1)));
        }
        int checkNumberCoordinate = Integer.parseInt(str2);
        if (checkNumberCoordinate < 1 || checkNumberCoordinate > gridSize){
            throw new InvalidTargetLocationException(String.format("Target location should end with a valid digit from 1 to %d",gridSize));
        }
        if (scannerOutput.length() == 3){
            int letterCoordinate = ConvertCharToIntCoordinate.convert(scannerOutput.charAt(0));
            int numberCoordinate = Integer.parseInt(scannerOutput,1,3,10) - 1;
            return grid.getTwoDList().get(letterCoordinate).get(numberCoordinate);
        }
        int letterCoordinate = ConvertCharToIntCoordinate.convert(scannerOutput.charAt(0));
        int numberCoordinate = Integer.parseInt(scannerOutput,1,2,10) - 1;
        return grid.getTwoDList().get(letterCoordinate).get(numberCoordinate);
    }
    private void validateShipLocationStringFormat(String toBeValidated, Ship shipType) throws InvalidPlacementException{
        int gridSize = players[0].getPlayerPieces().getShipGrid().getNColumns();
        String[] inputCoordinates = toBeValidated.split(" ");
        if (inputCoordinates.length != shipType.getSize()){
            throw new InvalidPlacementException(String.format("Must choose %d locations to place this ship", shipType.getSize()));
        }
        for (String currentString: inputCoordinates){
            currentString =currentString.replaceAll(" ","");
            if (currentString.length() > 3 || currentString.length() < 2){
                throw new InvalidPlacementException(String.format("Target locations should be a valid letter from %c",ConvertLetterCoordinateIntToChar.convert(0))
                        + String.format(" to %c",ConvertLetterCoordinateIntToChar.convert(gridSize - 1))
                        + String.format(" followed by 1 to %d as per the following example: C3",gridSize));
            }
        }
        for (String currentString: inputCoordinates){
            currentString = currentString.replaceAll(" ","");
            String str = currentString.substring(0,1);
            String str2 = currentString.substring(1,2);
            if (currentString.length() == 3){
                String str3 = currentString.substring(2,3);
                if (!str3.chars().allMatch(Character::isDigit)){
                    throw new InvalidPlacementException(String.format("Target locations should end with a valid digit from 1 to %d",gridSize));
                }
                str2 = str2 + str3;
            }
            if (!str.chars().allMatch(Character::isLetter)){
                throw new InvalidPlacementException(String.format("Target locations should begin with a valid letter from %c to %c",ConvertLetterCoordinateIntToChar.convert(0),ConvertLetterCoordinateIntToChar.convert(gridSize - 1)));
            }
            if (!str2.chars().allMatch(Character::isDigit)){
                throw new InvalidPlacementException(String.format("Target location should end with a valid digit from 1 to %d",gridSize));
            }
            int letterCoordinate = ConvertCharToIntCoordinate.convert(str.charAt(0));
            if (letterCoordinate < 0 || letterCoordinate >= gridSize){
                throw new InvalidPlacementException(String.format("Target locations should begin with a valid letter from %c to %c",ConvertLetterCoordinateIntToChar.convert(0),ConvertLetterCoordinateIntToChar.convert(gridSize - 1)));
            }
            int numberCoordinate = Integer.parseInt(str2);
            if (numberCoordinate < 1 || numberCoordinate > gridSize){
                throw new InvalidPlacementException(String.format("Target location should end with a valid digit from 1 to %d",gridSize));
            }
        }
    }
    private void generatePlayerList(int numberOfPlayers, int gridSize){
        if(numberOfPlayers > 1) {
            players = new Player[numberOfPlayers];
            for (int i = 0; i < numberOfPlayers; i++) {
                players[i] = new Player(gridSize, i);
            }
        }
        if(numberOfPlayers == 1){
            players = new Player[2];
            players[0] = new Player(gridSize,0);
            players[1] = new PlayerAI(gridSize,1,players[0].getPlayerPieces());
        }
    }

    public int getPlacementCount() {
        return placementCount;
    }
    public boolean isGameStatus(){
        checkForWinner();
        return gameStatus;
    }

    public Cell getLastAITargetCell() {
        return lastAITargetCell;
    }

    public Cell getLastTargetCell() {
        return lastTargetCell;
    }

    public List<Cell> getLastPlacedShip() {
        return lastPlacedShip;
    }

    public String getLastPlacedShipType() {
        return lastPlacedShipType;
    }
}
