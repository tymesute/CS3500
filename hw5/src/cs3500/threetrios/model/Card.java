package cs3500.threetrios.model;

import java.util.Objects;

/**
 * Card to be used in Three Trios game.
 */
public class Card {
  private final String cardName;
  private Color ownerColor;
  private final int north;
  private final int south;
  private final int east;
  private final int west;

  /**
   * Card to be used in three trios game.
   * @param cardName name of card to reference
   * @param ownerColor player color of card
   * @param north north attack value of card
   * @param south south attack value of card
   * @param east east attack value of card
   * @param west west attack value of card
   */
  public Card(String cardName, Color ownerColor, int north, int south, int east, int west) {
    if (cardName == null || ownerColor == null) {
      throw new IllegalArgumentException("Card name or owner color cannot be null.");
    }
    this.cardName = cardName;
    this.ownerColor = ownerColor;
    this.north = north;
    this.south = south;
    this.east = east;
    this.west = west;
  }

  /**
   * Returns this card's color.
   * @return player color of card
   */
  public Color getCardColor() {
    return this.ownerColor;
  }

  /**
   * Changes card color to the given color.
   * @param newOwnerColor color to be changed to
   */
  public void setOwnerColor(Color newOwnerColor) {
    this.ownerColor = newOwnerColor;
  }

  /**
   * Returns the name of this card.
   * @return name of card
   */
  public String getCardName() {
    return this.cardName;
  }

  /**
   * Returns the attack value of this card corresponding to the given direction.
   * @param direction direction of attack value to be checked
   * @return attack value of the given direction
   */
  public int getAttackValue(String direction) {
    switch (direction.toUpperCase()) {
      case "NORTH":
        return north;
      case "SOUTH":
        return south;
      case "EAST":
        return east;
      case "WEST":
        return west;
      default:
        throw new IllegalArgumentException("Invalid direction: " + direction);
    }
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Card)) {
      return false;
    }

    Card otherCard = (Card) other;
    return this.cardName.equals(otherCard.cardName) &&
            this.ownerColor.equals(otherCard.ownerColor) &&
            this.north == otherCard.north &&
            this.south == otherCard.south &&
            this.east == otherCard.east &&
            this.west == otherCard.west;
  }

  @Override
  public int hashCode() {
    return Objects.hash(ownerColor, north, south, east, west);
  }

}
