/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width times the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales this rectangle.
   *
   * @param factor the number to multiply the width and height by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare with
   * @return true iff this area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}