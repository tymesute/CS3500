package cs3500.threetrios.model;

import cs3500.threetrios.provider.model.Direction;
import cs3500.threetrios.provider.player.PlayerColor;

/**
 * An object adapter that adapts the Card implementation to the provider's
 * Card interface.
 */
public class CardAdapter implements cs3500.threetrios.provider.model.Card {
  private final Card adaptee;

  /**
   * Constructor for card adapter which takes in a Card object.
   * @param adaptee a card object.
   */
  public CardAdapter(Card adaptee) {
    this.adaptee = adaptee;
  }

  @Override
  public int getAttackValue(Direction direction) {
    return adaptee.getAttackValue(direction.name());
  }

  @Override
  public PlayerColor getColor() {
    return adaptee.getCardColor() == Color.RED ? PlayerColor.RED : PlayerColor.BLUE;
  }

  @Override
  public String cardName() {
    return adaptee.getCardName();
  }

  @Override
  public void setCardColor(PlayerColor color) {
    adaptee.setOwnerColor(color == PlayerColor.RED ? Color.RED : Color.BLUE);
  }

  @Override
  public void flipCard() {
    if (adaptee.getCardColor() == Color.RED) {
      adaptee.setOwnerColor(Color.BLUE);
    } else {
      adaptee.setOwnerColor(Color.RED);
    }
  }

  /**
   * A method to return adaptee of the class.
   * @return the adaptee object.
   */
  public Card getAdaptee() {
    return this.adaptee;
  }
}
