package cs3500.threetrios.controller;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.strategies.ThreeTriosStrategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Mock class for human player implementation.
 */
public class MockHumanPlayer implements Player {
  private final Color color;
  private final List<Card> hand;

  /**
   * Constructor for mock player class.
   * @param color color of player.
   */
  public MockHumanPlayer(Color color) {
    this.color = color;
    this.hand = new ArrayList<>();
  }

  @Override
  public Color getPlayerColor() {
    return color;
  }

  @Override
  public List<Card> getHand() {
    return hand;
  }

  @Override
  public boolean isHuman() {
    return true;
  }

  @Override
  public void setHand(List<Card> hand) {
    this.hand.clear();
    this.hand.addAll(hand);
  }

  @Override
  public Card getCardFromHand(int index) {
    return hand.get(index);
  }

  @Override
  public boolean removeFromHand(Card card) {
    return hand.remove(card);
  }

  @Override
  public ThreeTriosStrategy getStrategy() {
    return null;
  }
}
