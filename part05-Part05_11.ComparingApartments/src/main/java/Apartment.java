
public class Apartment {

    private int rooms;
    private int squares;
    private int pricePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.pricePerSquare = pricePerSquare;
    }

    public boolean largerThan(Apartment compared) {
        if (squares > compared.squares) {
            return true;
        } else {
            return false;
        }
    }

    public int priceDifference(Apartment compared) {
        int thisPrice = pricePerSquare * squares;
        int comparedPrice = compared.pricePerSquare * compared.squares;

        if (thisPrice > comparedPrice) {
            return thisPrice - comparedPrice;
        } else {
            return comparedPrice - thisPrice;
        }
    }
    
    public boolean moreExpensiveThan(Apartment compared){
        int thisPrice = pricePerSquare * squares;
        int comparedPrice = compared.pricePerSquare * compared.squares;
        
        if (thisPrice > comparedPrice) {
            return true;
        } else {
            return false;
        }
    }

}
