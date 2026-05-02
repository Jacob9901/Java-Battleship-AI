package BattleshipGame;

import java.util.UUID;

public class Player {
    private Pieces playerPieces;
    private String playerId;
    private boolean status;
    private int healthPoints;
    private final int playerNumber;
    private boolean isHuman;

    public Player(int gridSize, int playerNumber){
        generatePlayerId();
        generatePlayerPieces(gridSize);
        status = true;
        healthPoints = playerPieces.getShips().size();
        this.playerNumber = playerNumber;
        this.isHuman = true;
    }
    private void generatePlayerPieces(int gridSize){
        this.playerPieces = new Pieces(gridSize,playerId);
    }
    private void generatePlayerId(){
        this.playerId = UUID.randomUUID().toString();
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public boolean getStatus() {
        return this.status;
    }

    public int getPlayerNumber(){
        return this.playerNumber;
    }

    public boolean isHuman() {
        return isHuman;
    }

    public void setHuman(boolean human) {
        isHuman = human;
    }

    public int getHealthPoints(){
        return this.healthPoints;
    }

    public void takeDamage(){
        healthPoints--;
        if (healthPoints == 0){
            this.status = false;
        }
    }
    public Pieces getPlayerPieces() {
        return playerPieces;
    }
}
