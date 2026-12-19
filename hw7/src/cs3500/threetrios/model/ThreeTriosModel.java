package cs3500.threetrios.model;

import java.util.List;

/**
 * Model interface to represent a game of Three Trios, where two players take turn placing cards
 * with attack values for each cardinal direction. If a card is placed with an attack value greater
 * than an adjacent card's attack value facing the card that belongs to the other player, the card
 * "flips" and now belongs to the other player. The winner is determined by whoever owns the most
 * cards at the end of the game.
 */
public interface ThreeTriosModel extends ReadonlyThreeTriosModel {

  /**
   * Initializes Three Trios game.
   * @param gridConfig grid to be used in the game
   * @param deck deck of cards to be used in the game
   * @param random whether to shuffle the deck of cards or not
   */
  void startGame(Tile[][] gridConfig, List<Card> deck,
                 boolean random, Player player1, Player player2);

  /**
   * Plays a card to the grid.
   * @param card card to be played
   * @param row row to place the card
   * @param column column to place the card
   */
  void playToGrid(Card card, int row, int column);


  // Assignment 7
  void addModelListener(ModelListener listener);

  void switchTurn();

}
