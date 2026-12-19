package cs3500.threetrios.model;

import cs3500.threetrios.strategies.ThreeTriosStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * AI player that makes it moves based on a given ThreeTriosStrategy.
 */
public class MachinePlayer implements Player {
  private List<Card> hand;
  private final ThreeTriosStrategy strategy;

  /**
   * Machine player that plays based on a given strategy.
   * @param hand hand of the player
   * @param strategy strategy of the player to be used
   */
  public MachinePlayer(List<Card> hand, ThreeTriosStrategy strategy) {
    if (hand == null || strategy == null) {
      throw new IllegalArgumentException("Hand and strategy cannot be null.");
    }
    this.hand = new ArrayList<>(hand);
    this.strategy = strategy;
  }

  @Override
  public Color getPlayerColor() {
    return hand.isEmpty() ? null : hand.get(0).getCardColor();
  }

  @Override
  public List<Card> getHand() {
    return this.hand;
  }

  public ThreeTriosStrategy getStrategy() {
    return this.strategy;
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
    return false;
  }

  @Override
  public void setHand(List<Card> hand) {
    this.hand = hand;
  }

  @Override
  public boolean removeFromHand(Card card) {
    return hand.remove(card);
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof MachinePlayer)) {
      return false;
    }
    MachinePlayer that = (MachinePlayer) other;
    return this.hand.equals(that.getHand())
            && this.strategy.equals(that.getStrategy());
  }

  @Override
  public int hashCode() {
    return Objects.hash(hand, strategy);
  }

}
