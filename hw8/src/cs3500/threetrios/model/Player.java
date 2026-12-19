package cs3500.threetrios.model;

import java.util.List;

import cs3500.threetrios.strategies.ThreeTriosStrategy;

/**
 * Interface for a player in a Three Trios game.
 * Players are visually represented by colors, either Red or Blue.
 */
public interface Player {

  /**
   * Returns the color that represents this player.
   * @return player color
   */
  Color getPlayerColor();

  /**
   * Returns this player's hand.
   * @return player hand
   */
  List<Card> getHand();

  /**
   * Removes the given card from the player's hand.
   * @param card card to be removed from hand
   * @return true iff the given card is found in the hand
   */
  boolean removeFromHand(Card card);

  /**
   * Sets the players hand to the given list of cards.
   * @param card new hand
   */
  void setHand(List<Card> card);

  /**
   * Returns the card in the player's hand at the given index.
   * @param index index to search for card
   * @return card at the given index
   */
  Card getCardFromHand(int index);

  /**
   * Returns true if the player is human, false if the player is a machine.
   * @return true if player is human, false if machine
   */
  boolean isHuman();

  /**
   * Returns the strategy of the machine player. If the player is human, does nothing.
   * @return strategy of machine player
   */
  ThreeTriosStrategy getStrategy();


}
