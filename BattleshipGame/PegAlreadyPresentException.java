package BattleshipGame;

public class PegAlreadyPresentException extends Exception{
    public PegAlreadyPresentException(){
        super();
    }
    public PegAlreadyPresentException(String message){
        super(message);
    }
    public PegAlreadyPresentException(String message, Throwable cause){
        super(message, cause);
    }
}
