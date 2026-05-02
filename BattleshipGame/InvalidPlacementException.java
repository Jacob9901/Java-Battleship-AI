package BattleshipGame;

public class InvalidPlacementException extends Exception{
    public InvalidPlacementException(){
        super();
    }
    public InvalidPlacementException(String message){
        super(message);
    }
    public InvalidPlacementException(String message, Throwable cause){
        super(message, cause);
    }
}
