package liskonSubstitutionPriniciple;

public class Rectangle extends Shape {
	protected int width;
    protected int height;

    public Rectangle() {
    }

    public Rectangle(int width, int height) {
        setWidth(width);
        setHeight(height);
    }

    public void setWidth(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive.");
        }
        this.width = width;
    }

    public void setHeight(int height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive.");
        }
        this.height = height;
    }

    @Override
    public int calculateArea() {
        return width * height;
    }


}
