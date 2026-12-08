/**
 * A rectangle with height and width.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the specified dimensions.
     *
     * @param width the rectangle's width
     * @param height the rectangle's height
     */
    public Rectangle(double w,double h){
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the rectangle's area
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Returns if this rectangle is larger than the other given.
     * @param other
     * @return
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
