package cs3500.threetrios.model;

import java.util.List;
import java.util.Objects;

import cs3500.threetrios.strategies.ThreeTriosStrategy;

/**
 * Human player to play in Three Trios game.
 */
public class HumanPlayer implements Player {
  private List<Card> hand;

  /**
   * Instantiates human player in three trios game.
   * @param hand player's hand
   */
  public HumanPlayer(List<Card> hand) {
    if (hand == null) {
      throw new IllegalArgumentException("Hand cannot be null.");
    }
    this.hand = hand;
  }

  @Override
  public Color getPlayerColor() {
    return hand.isEmpty() ? null : hand.get(0).getCardColor();
  }

  @Override
  public List<Card> getHand() {
    return hand;
  }

  @Override
  public Card getCardFromHand(int index) {
    if (index < 0 || index >= hand.size()) {
      throw new IllegalArgumentException("Index out of bounds.");
    }
    return hand.get(index);
  }

  @Override
  public boolean isHuman() {
    return true;
  }

  @Override
  public ThreeTriosStrategy getStrategy() {
    return null;
  }

  @Override
  public void setHand(List<Card> hand) {
    this.hand = hand;
  }

  // After playToGrid, card should be removed from hand CONTROLLER'S JOB
  @Override
  public boolean removeFromHand(Card card) {
    return hand.remove(card);
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof HumanPlayer)) {
      return false;
    }
    HumanPlayer that = (HumanPlayer) other;
    return this.hand.equals(that.getHand());
  }


  @Override
  public int hashCode() {
    return Objects.hash(hand);
  }
}
