package BattleshipGame;

public class InvalidTargetLocationException extends Exception{
    public InvalidTargetLocationException(){
        super();
    }
    public InvalidTargetLocationException(String message){
        super(message);
    }
    public InvalidTargetLocationException(String message, Throwable cause){
        super(message, cause);
    }
}
