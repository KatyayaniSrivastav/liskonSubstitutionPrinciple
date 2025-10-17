package liskonSubstitutionPriniciple;

public class Square extends Shape {
	private int side;

    public Square() {
        
    }

    public Square(int side) {
        setSide(side);
    }

    public void setSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side must be positive");
        }
        this.side = side;
    }

    @Override
    public int calculateArea() {
        return side * side;
    }
}



