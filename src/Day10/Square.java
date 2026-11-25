package Day10;

/**
 * Coded By: Era Boy
 * Version: v0.1.0
 **/

public class Square {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int area(){
        return side*side;
    }
}