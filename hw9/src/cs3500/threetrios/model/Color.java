package cs3500.threetrios.model;

/**
 * Color to represent a player in three trios game.
 */
public enum Color {
  BLUE("BLUE"), RED("RED");

  private final String colorText;

  Color(String colorText) {
    this.colorText = colorText;
  }

  @Override
  public String toString() {
    return colorText;
  }
}
