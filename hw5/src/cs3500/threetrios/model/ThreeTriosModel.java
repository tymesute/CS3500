package cs3500.threetrios.model;

import java.util.List;

/**
 * Model interface to represent a game of Three Trios, where two players take turn placing cards
 * with attack values for each cardinal direction. If a card is placed with an attack value greater
 * than an adjacent card's attack value facing the card that belongs to the other player, the card
 * "flips" and now belongs to the other player. The winner is determined by whoever owns the most
 * cards at the end of the game.
 */
public interface ThreeTriosModel {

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

  /**
   * Returns the player whose turn it is.
   * @return current player
   */
  Player getCurrentPlayer();

  /**
   * Returns the number of rows in the game.
   * @return rows
   */
  int getRows();

  /**
   * Returns the number of columns in the game.
   * @return columns
   */
  int getColumns();

  /**
   * Returns the tile at the given grid coordinates.
   * @param row row of tile
   * @param col column of tile
   * @return tile at the given grid coordinates
   */
  Tile getTile(int row, int col);

  /**
   * Checks if the game is over (all cells are filled).
   * @return true iff game is over
   */
  boolean isGameOver();

  /**
   * Returns the winner of the game.
   * Requires game to be over.
   * @return player that won
   */
  Player getWinner();
}
