/**
 * A rectangle with width/height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle object with given width/height.
   *
   * @param width the rectangle's width
   * @param height the rectangle's height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies dimensions by factor.
   *
   * @param factor the amount to multiply each dimension by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare against
   * @return whether this rectangle's area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
