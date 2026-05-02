package BattleshipGame;

public class Cell {
    private boolean hasPeg;
    private boolean hasShip;
    private final int letterCoordinate;
    private final int numberCoordinate;
    private final String id;
    private String shipTypeOnCell;
    private Peg occupyingPeg;

    public Cell(int letterCoordinate, int numberCoordinate){
        this.letterCoordinate = letterCoordinate;
        this.numberCoordinate = numberCoordinate;
        this.hasPeg = false;
        this.hasShip = false;
        this.id = String.format("%c%d",convertLetterCoordinateIntToChar(letterCoordinate),numberCoordinate + 1);
    }
    private char convertLetterCoordinateIntToChar(int toBeConverted){
       return ConvertLetterCoordinateIntToChar.convert(toBeConverted);
    }

    public boolean hasPeg() {
        return hasPeg;
    }
    public boolean hasShip(){
        return hasShip;
    }
    public void registerPeg(Peg pegType){
        this.hasPeg = true;
        this.occupyingPeg = pegType;
    }
    public void registerShip(String shipType){
        this.hasShip = true;
        this.shipTypeOnCell = shipType;
    }

    public String getId(){
        return id;
    }

    public String getShipTypeOnCell(){
        return shipTypeOnCell;
    }

    public int getLetterCoordinate(){
        return letterCoordinate;
    }
    public int getNumberCoordinate(){
        return numberCoordinate;
    }
    @Override
    public String toString(){
        return "letter coordinate: " + letterCoordinate + "\nnumber coordinate: " + numberCoordinate;
    }
    public Peg getOccupyingPeg(){
        return occupyingPeg;
    }
    @Override
    public boolean equals(Object o){
        if (o == null){
            return false;
        }
        if (o == this){
            return true;
        }
        if (!(o instanceof Cell c)){
            return false;
        }
        return this.hasPeg == c.hasPeg && this.hasShip == c.hasShip && this.id.equals(c.id) && this.shipTypeOnCell.equals(c.shipTypeOnCell) && this.numberCoordinate == c.numberCoordinate && this.letterCoordinate == c.letterCoordinate;
    }
    @Override
    public int hashCode(){
        int one = id != null ? id.hashCode() : 0;
        int two = hasPeg ? 1237 : 1231;
        int three = hasShip ? 1327 : 1319;
        int four = Integer.hashCode(letterCoordinate);
        int five = Integer.hashCode(numberCoordinate);
        int result = 0;
        result += 47* (result + two);
        result += 47* (result + three);
        result += result + four;
        result += result + five;
        result = result + one;
        return result;
    }
}
