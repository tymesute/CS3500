package cs3500.solored.model.hw02;

/**
 * Enumeration of all possible card colors.
 */
public enum CardColor {
  RED("R", 1),
  ORANGE("O", 2),
  BLUE("B", 3),
  INDIGO("I", 4),
  VIOLET("V", 5);

  private final String colorString;
  private final int order;

  /**
   * Constructor for the card colors.
   * @param colorString String representation of the color.
   * @param order ordering of color based on game representation.
   */
  CardColor(final String colorString, int order) {
    this.colorString = colorString;
    this.order = order;
  }

  @Override
  public String toString() {
    return colorString;
  }

  /**
   * Returns the ordering of the card color.
   * @return order of color.
   */
  public int getOrder() {
    return order;
  }
}

